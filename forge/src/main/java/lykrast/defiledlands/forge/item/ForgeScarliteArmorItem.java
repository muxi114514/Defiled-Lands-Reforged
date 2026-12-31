package lykrast.defiledlands.forge.item;

import lykrast.defiledlands.client.ScarliteArmorModels;
import lykrast.defiledlands.common.item.ScarliteArmorItem;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.client.extensions.common.IClientItemExtensions;

import java.util.function.Consumer;

/** Scarlite armor with its own model instead of the vanilla armor shape. */
public class ForgeScarliteArmorItem extends ScarliteArmorItem {
    public ForgeScarliteArmorItem(ArmorItem.Type type, Item.Properties properties) {
        super(type, properties);
    }

    @Override
    public void initializeClient(Consumer<IClientItemExtensions> consumer) {
        consumer.accept(new IClientItemExtensions() {
            @Override
            public HumanoidModel<?> getHumanoidArmorModel(LivingEntity entity, ItemStack stack, EquipmentSlot slot,
                    HumanoidModel<?> original) {
                return ScarliteArmorModels.forSlot(slot, original);
            }
        });
    }
}
