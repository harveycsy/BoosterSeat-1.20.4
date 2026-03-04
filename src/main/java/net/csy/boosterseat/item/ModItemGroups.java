package net.csy.boosterseat.item;

import net.csy.boosterseat.BoosterSeat;
import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroup;
import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroupEntries;
import net.minecraft.item.ItemGroup;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;

public class ModItemGroups {
    public static final ItemGroup SPOON_GROUP = Registry.register(Registries.ITEM_GROUP,
            new Identifier(BoosterSeat.MOD_ID, "spoons"),
            FabricItemGroup.builder().displayName(Text.translatable("itemgroup.spoons"))
                    .icon(() -> new ItemStack(ModItems.WOODENSPOON)).entries((displayContext, entries) -> {
                        entries.add(ModItems.WOODENSPOON);
                        entries.add(ModItems.STONESPOON);

                    }).build());


    public static void registerItemGroups() {
        BoosterSeat.LOGGER.info("Registering Custom Item Groups for " +BoosterSeat.MOD_ID);
    }
}
