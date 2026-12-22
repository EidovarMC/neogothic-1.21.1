package dev.eidovarmc.neogothic;

import com.jcraft.jorbis.Block;
import com.mojang.logging.LogUtils;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.CreativeModeTabs;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;
import org.slf4j.Logger;

@Mod(NeoGothic.MODID)
public class NeoGothic {
    public static final String MODID = "neogothic";
    public static final Logger LOGGER = LogUtils.getLogger();


    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(MODID);
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, MODID);


    public static final DeferredItem<BlockItem> EXAMPLE_BLOCK_ITEM = ITEMS.registerSimpleBlockItem("example_block", NeoGothicBlocks.EXAMPLE_BLOCK);
    public static final DeferredItem<BlockItem> EXAMPLE_BLOCK_ITEM2 = ITEMS.registerSimpleBlockItem("example_block2", NeoGothicBlocks.EXAMPLE_BLOCK2);
    public static final DeferredItem<BlockItem> EXAMPLE_WALL_BLOCK_ITEM = ITEMS.registerSimpleBlockItem("example_wall_block", NeoGothicBlocks.EXAMPLE_WALL_BLOCK);
    public static final DeferredItem<BlockItem> EXAMPLE_STAIRS_BLOCK_ITEM = ITEMS.registerSimpleBlockItem("example_stairs_block", NeoGothicBlocks.EXAMPLE_STAIRS_BLOCK);
    public static final DeferredItem<BlockItem> EXAMPLE_SLAB_ITEM = ITEMS.registerSimpleBlockItem("example_slab_block", NeoGothicBlocks.EXAMPLE_SLAB_BLOCK);

    public static final DeferredHolder<CreativeModeTab, CreativeModeTab> EXAMPLE_TAB = CREATIVE_MODE_TABS.register("example_tab", () -> CreativeModeTab.builder()
            .title(Component.translatable("itemGroup.neogothic"))
            .withTabsBefore(CreativeModeTabs.COMBAT)
            .icon(() -> EXAMPLE_BLOCK_ITEM.get().getDefaultInstance())
            .displayItems((parameters, output) -> {
                output.accept(EXAMPLE_BLOCK_ITEM.get());
                output.accept(EXAMPLE_BLOCK_ITEM2.get());
                output.accept(EXAMPLE_WALL_BLOCK_ITEM.get());
                output.accept(EXAMPLE_STAIRS_BLOCK_ITEM.get());
                output.accept(EXAMPLE_SLAB_ITEM.get());
            }).build());



    public NeoGothic(IEventBus modEventBus, ModContainer modContainer) {
        modEventBus.addListener(this::commonSetup);

        NeoGothicBlocks.BLOCKS.register(modEventBus);

        ITEMS.register(modEventBus);

        CREATIVE_MODE_TABS.register(modEventBus);

    }

    private void commonSetup(FMLCommonSetupEvent event) {
        LOGGER.info("HELLO FROM COMMON SETUP");
    }
}
