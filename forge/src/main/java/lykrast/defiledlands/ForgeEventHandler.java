package lykrast.defiledlands;

import lykrast.defiledlands.common.registry.ModBlocks;
import lykrast.defiledlands.common.registry.ModEffects;
import lykrast.defiledlands.common.util.PlantUtils;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.LevelChunk;
import net.minecraft.world.phys.AABB;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.event.entity.living.LivingHurtEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = DefiledLandsMod.MOD_ID, bus = Mod.EventBusSubscriber.Bus.FORGE)
public class ForgeEventHandler {
    // how far around a blastem the chunks have to be loaded before it may explode
    private static final int BLASTEM_EXPLOSION_CHECK_RADIUS = 2;

    @SubscribeEvent
    public static void onLivingHurt(LivingHurtEvent event) {
        LivingEntity entity = event.getEntity();
        MobEffectInstance effect = entity.getEffect(ModEffects.VULNERABILITY.get());
        if (effect != null) {
            float multiplier = 1.0f + (0.2f * (effect.getAmplifier() + 1));
            event.setAmount(event.getAmount() * multiplier);
        }
    }

    @SubscribeEvent
    public static void onLevelTick(TickEvent.LevelTickEvent event) {
        if (event.phase != TickEvent.Phase.END) return;
        if (!(event.level instanceof ServerLevel level)) return;
        if (level.getGameTime() % 10 != 0) return;

        level.getAllEntities().forEach(entity -> {
            if (entity instanceof LivingEntity living && PlantUtils.vulnerableToBlastem(living)) {
                checkBlastemAround(level, living);
            }
        });
    }

    private static void checkBlastemAround(ServerLevel level, LivingEntity entity) {
        AABB box = entity.getBoundingBox().inflate(0.1);
        int minX = (int) Math.floor(box.minX);
        int minY = (int) Math.floor(box.minY);
        int minZ = (int) Math.floor(box.minZ);
        int maxX = (int) Math.floor(box.maxX);
        int maxY = (int) Math.floor(box.maxY);
        int maxZ = (int) Math.floor(box.maxZ);

        // only looks in chunks that are already loaded, so this never makes the server load one
        int cachedChunkX = Integer.MIN_VALUE;
        int cachedChunkZ = Integer.MIN_VALUE;
        LevelChunk cachedChunk = null;

        for (int x = minX; x <= maxX; x++) {
            for (int y = minY; y <= maxY; y++) {
                for (int z = minZ; z <= maxZ; z++) {
                    int chunkX = x >> 4;
                    int chunkZ = z >> 4;
                    if (chunkX != cachedChunkX || chunkZ != cachedChunkZ) {
                        cachedChunkX = chunkX;
                        cachedChunkZ = chunkZ;
                        cachedChunk = level.getChunkSource().getChunkNow(chunkX, chunkZ);
                    }
                    if (cachedChunk == null) continue;

                    BlockPos pos = new BlockPos(x, y, z);
                    BlockState state = cachedChunk.getBlockState(pos);
                    if (state.is(ModBlocks.BLASTEM.get())) {
                        if (!hasLoadedExplosionArea(level, pos)) return;
                        level.setBlock(pos, state, 2);
                        boolean mobGriefing = level.getGameRules().getBoolean(
                                net.minecraft.world.level.GameRules.RULE_MOBGRIEFING);
                        level.explode(null,
                                pos.getX() + 0.5, pos.getY() + 0.5, pos.getZ() + 0.5,
                                1.0F, mobGriefing, Level.ExplosionInteraction.MOB);
                        return;
                    }
                }
            }
        }
    }

    private static boolean hasLoadedExplosionArea(ServerLevel level, BlockPos center) {
        int minChunkX = (center.getX() - BLASTEM_EXPLOSION_CHECK_RADIUS) >> 4;
        int maxChunkX = (center.getX() + BLASTEM_EXPLOSION_CHECK_RADIUS) >> 4;
        int minChunkZ = (center.getZ() - BLASTEM_EXPLOSION_CHECK_RADIUS) >> 4;
        int maxChunkZ = (center.getZ() + BLASTEM_EXPLOSION_CHECK_RADIUS) >> 4;

        for (int chunkX = minChunkX; chunkX <= maxChunkX; chunkX++) {
            for (int chunkZ = minChunkZ; chunkZ <= maxChunkZ; chunkZ++) {
                if (level.getChunkSource().getChunkNow(chunkX, chunkZ) == null) return false;
            }
        }
        return true;
    }
}
