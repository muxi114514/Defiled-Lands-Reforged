package lykrast.defiledlands.common.item;

import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.Item;

public class ScarliteArmorItem extends ArmorItem {
    // the loader can swap this for its own subclass (Forge needs one for the custom armor model)
    private static volatile Factory factory = ScarliteArmorItem::new;

    public static void setFactory(Factory factory) {
        ScarliteArmorItem.factory = factory;
    }

    public static ScarliteArmorItem of(ArmorItem.Type type) {
        return factory.create(type, new Item.Properties());
    }

    public ScarliteArmorItem(ArmorItem.Type type, Item.Properties properties) {
        super(ModArmorMaterials.SCARLITE, type, properties);
    }

    @FunctionalInterface
    public interface Factory {
        ScarliteArmorItem create(ArmorItem.Type type, Item.Properties properties);
    }
}
