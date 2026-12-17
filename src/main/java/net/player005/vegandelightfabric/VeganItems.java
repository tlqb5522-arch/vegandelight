package net.player005.vegandelightfabric;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Function;
import net.minecraft.core.Registry;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.component.Consumables;
import net.minecraft.world.level.storage.loot.providers.number.ints.ContextIntProviders;
import vectorwing.farmersdelight.common.FoodValues;
import vectorwing.farmersdelight.common.item.ConsumableItem;

public final class VeganItems {
    private VeganItems() {
    }

    // Thứ tự hiện trong tab sáng tạo
    public static final List<Item> ALL = new ArrayList<>();

    public static final Item SOYBEAN = register("soybean", props -> new BlockItem(VeganBlocks.SOYBEAN_CROP, props),
            food(1, 0.1F).compostable(ContextIntProviders.COMPOSTABLE_LOW_MEDIUM));
    public static final Item SALT = register("salt", Item::new, new Item.Properties());

    // Đậu phụ
    public static final Item TOFU = register("tofu", Item::new, food(4, 0.4F));
    public static final Item TOFU_SLICES = register("tofu_slices", Item::new, food(2, 0.1F));
    public static final Item COOKED_TOFU = register("cooked_tofu", Item::new, food(4, 0.4F));
    public static final Item COOKED_TOFU_SLICES = register("cooked_tofu_slices", Item::new, food(2, 0.1F));
    public static final Item SMOKED_TOFU = register("smoked_tofu", Item::new, food(4, 0.4F));
    public static final Item SMOKED_TOFU_SLICES = register("smoked_tofu_slices", Item::new, food(2, 0.1F));
    public static final Item COOKED_SMOKED_TOFU = register("cooked_smoked_tofu", Item::new, food(4, 0.4F));
    public static final Item COOKED_SMOKED_TOFU_SLICES = register("cooked_smoked_tofu_slices", Item::new, food(2, 0.1F));
    public static final Item SILKEN_TOFU = register("silken_tofu", ConsumableItem::new,
            food(4, 0.4F).craftRemainder(Items.BOWL).stacksTo(16));
    public static final Item MINCED_TOFU = register("minced_tofu", Item::new, food(2, 0.1F));
    public static final Item TOFU_PATTY = register("tofu_patty", Item::new, food(2, 0.1F));
    public static final Item TOFISH = register("tofish", Item::new, food(3, 0.4F));
    public static final Item COOKED_TOFISH = register("cooked_tofish", Item::new, food(3, 0.4F));
    public static final Item SMOKED_TOFISH = register("smoked_tofish", Item::new, food(3, 0.4F));
    public static final Item COOKED_SMOKED_TOFISH = register("cooked_smoked_tofish", Item::new, food(3, 0.4F));
    public static final Item TOFISH_ROLL = register("tofish_roll", Item::new, food(5, 0.4F));
    public static final Item SMOKED_TOFISH_ROLL = register("smoked_tofish_roll", Item::new, food(5, 0.4F));

    // Sữa đậu nành và sốt táo (bản 26.3 không còn chất lỏng đặt được: xô chỉ để uống / làm nguyên liệu)
    // Uống vào xoá 1 hiệu ứng như Chai sữa của Farmer's Delight (dòng mô tả "farmersdelight.tooltip.soymilk_*" có sẵn trong lang)
    public static final Item SOYMILK_BUCKET = register("soymilk_bucket", props -> new ConsumableItem(props, false, true),
            drink(Items.BUCKET, 1).component(DataComponents.CONSUMABLE, FoodValues.ConsumableValues.MILK_BOTTLE));
    public static final Item SOYMILK_BOTTLE = register("soymilk_bottle", props -> new ConsumableItem(props, false, true),
            drink(Items.GLASS_BOTTLE, 16).component(DataComponents.CONSUMABLE, FoodValues.ConsumableValues.MILK_BOTTLE));
    public static final Item APPLESAUCE_BUCKET = register("applesauce_bucket", ConsumableItem::new,
            drink(Items.BUCKET, 1).food(new FoodProperties.Builder().nutrition(2).saturationModifier(0.4F).build()));
    public static final Item APPLESAUCE = register("applesauce", ConsumableItem::new,
            food(2, 0.4F).craftRemainder(Items.BOWL).stacksTo(16));
    public static final Item LEATHER_SUBSTITUTE = register("leather_substitute", Item::new, new Item.Properties());

    private static Item.Properties food(int nutrition, float saturation) {
        return new Item.Properties().food(new FoodProperties.Builder().nutrition(nutrition).saturationModifier(saturation).build());
    }

    private static Item.Properties drink(Item container, int stackSize) {
        return new Item.Properties()
                .component(DataComponents.CONSUMABLE, Consumables.DEFAULT_DRINK)
                .craftRemainder(container)
                .stacksTo(stackSize);
    }

    private static Item register(String name, Function<Item.Properties, Item> factory, Item.Properties properties) {
        ResourceKey<Item> key = ResourceKey.create(Registries.ITEM, VeganDelightMod.id(name));
        Item item = Registry.register(BuiltInRegistries.ITEM, key, factory.apply(properties.setId(key)));
        ALL.add(item);
        return item;
    }

    static void initialize() {
    }
}
