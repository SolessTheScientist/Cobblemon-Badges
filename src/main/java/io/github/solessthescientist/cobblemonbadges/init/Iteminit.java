package io.github.solessthescientist.cobblemonbadges.init;

import io.github.solessthescientist.cobblemonbadges.CobblemonBadges;
import net.minecraft.item.Item;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

public class Iteminit {
    public static final Item BOULDER_BADGE = register("boulder_badge", new Item(new Item.Settings()));
    public static final Item CASCADE_BADGE = register("cascade_badge", new Item(new Item.Settings()));
    public static final Item THUNDER_BADGE = register("thunder_badge", new Item(new Item.Settings()));
    public static final Item RAINBOW_BADGE = register("rainbow_badge", new Item(new Item.Settings()));
    public static final Item SOUL_BADGE = register("soul_badge", new Item(new Item.Settings()));
    public static final Item MARSH_BADGE = register("marsh_badge", new Item(new Item.Settings()));
    public static final Item VOLCANO_BADGE = register("volcano_badge", new Item(new Item.Settings()));
    public static final Item EARTH_BADGE = register("earth_badge", new Item(new Item.Settings()));

    public static  <T extends Item> T register(String name, T item) {
        return Registry.register(Registries.ITEM, CobblemonBadges.id(name), item);
    }

    public static void load() {}
}
