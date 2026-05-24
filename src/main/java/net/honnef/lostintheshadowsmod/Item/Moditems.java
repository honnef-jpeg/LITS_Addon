package net.honnef.lostintheshadowsmod.Item;

import net.honnef.lostintheshadowsmod.LostInTheShadowsMod;
import net.minecraft.world.item.Item;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class Moditems {
    public static final DeferredRegister<Item> ITEMS =
            DeferredRegister.create(ForgeRegistries.ITEMS, LostInTheShadowsMod.MOD_ID);

    public static final RegistryObject<Item> CAPSULAVAZIA = ITEMS.register("capsulavazia",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> PO_BLACK_TEA = ITEMS.register("poblacktealeaf",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> PO_GREEN_TEA = ITEMS.register("pogreentealeaf",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> PO_SUPRESOR = ITEMS.register("posupresor",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> PO_ADRENALINE = ITEMS.register("poadrenaline",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> ADRENALINE_PILL = ITEMS.register("adrenalinepill",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> ANXIETY_PILL = ITEMS.register("anxietypill",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> MIX_MEDICINES = ITEMS.register("mixmedicines",
            () -> new Item(new Item.Properties()));

    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
    }
}
