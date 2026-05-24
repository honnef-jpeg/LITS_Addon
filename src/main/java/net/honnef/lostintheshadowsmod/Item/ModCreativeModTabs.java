package net.honnef.lostintheshadowsmod.Item;

import net.honnef.lostintheshadowsmod.LostInTheShadowsMod;
import net.honnef.lostintheshadowsmod.block.ModBlocks;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;

public class ModCreativeModTabs {
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, LostInTheShadowsMod.MOD_ID);
    public  static final RegistryObject<CreativeModeTab> LOSTINTHESHADOWS_TAB = CREATIVE_MODE_TABS.register("lost_in_the_shadows",
            () -> CreativeModeTab.builder().icon(() -> new ItemStack(Moditems.PO_BLACK_TEA.get()))
                    .title(Component.translatable("creativetab.lost_in_the_shadows_tab"))
                    .displayItems((pParameters, pOutput) -> {
                        pOutput.accept(Moditems.CAPSULAVAZIA.get());
                        pOutput.accept(Moditems.PO_BLACK_TEA.get());
                        pOutput.accept(Moditems.PO_GREEN_TEA.get());
                        pOutput.accept(Moditems.PO_ADRENALINE.get());
                        pOutput.accept(Moditems.PO_SUPRESOR.get());
                        pOutput.accept(Moditems.ADRENALINE_PILL.get());
                        pOutput.accept(Moditems.ANXIETY_PILL.get());
                        pOutput.accept(Moditems.MIX_MEDICINES.get());

                        pOutput.accept(ModBlocks.EMPTY_BLOCK.get());
                    })
                    .build());


    public static void register(IEventBus eventBus) {
        CREATIVE_MODE_TABS.register(eventBus);
    }

}
