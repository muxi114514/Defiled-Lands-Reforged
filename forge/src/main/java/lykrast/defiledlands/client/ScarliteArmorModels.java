package lykrast.defiledlands.client;

import lykrast.defiledlands.client.model.ScarliteArmorModel;
import lykrast.defiledlands.common.registry.ModModelLayers;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.geom.EntityModelSet;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;

/** The baked scarlite armor models: the outer one for helmet, chestplate and boots, the inner one for leggings. */
public final class ScarliteArmorModels {
    private static volatile ScarliteArmorModel outer;
    private static volatile ScarliteArmorModel inner;

    private ScarliteArmorModels() {
    }

    public static void reload(EntityModelSet models) {
        outer = new ScarliteArmorModel(models.bakeLayer(ModModelLayers.SCARLITE_ARMOR_OUTER));
        inner = new ScarliteArmorModel(models.bakeLayer(ModModelLayers.SCARLITE_ARMOR_INNER));
    }

    public static HumanoidModel<?> forSlot(EquipmentSlot slot, HumanoidModel<?> original) {
        ScarliteArmorModel model = slot == EquipmentSlot.LEGS ? inner : outer;
        if (model == null) {
            reload(Minecraft.getInstance().getEntityModels());
            model = slot == EquipmentSlot.LEGS ? inner : outer;
            if (model == null) {
                return original;
            }
        }

        copyPose(original, model);
        model.setupForSlot(slot);
        return model;
    }

    @SuppressWarnings("unchecked") // the wearer's exact entity type doesn't matter for copying the pose
    private static void copyPose(HumanoidModel<?> original, ScarliteArmorModel target) {
        ((HumanoidModel<LivingEntity>) original).copyPropertiesTo(target);
    }
}
