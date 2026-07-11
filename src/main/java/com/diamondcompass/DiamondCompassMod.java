package com.diamondcompass;

import net.fabricmc.api.ModInitializer;
import net.minecraft.item.Item;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

public class DiamondCompassMod implements ModInitializer {
    public static final String MOD_ID = "diamondcompass";

    public static final Item DIAMOND_COMPASS = new DiamondCompassItem(
            new Item.Settings().maxCount(1));

    @Override
    public void onInitialize() {
        Registry.register(Registries.ITEM, new Identifier(MOD_ID, "diamond_compass"), DIAMOND_COMPASS);
    }
}