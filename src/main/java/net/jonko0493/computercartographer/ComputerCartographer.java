package net.jonko0493.computercartographer;

import dan200.computercraft.api.peripheral.PeripheralCapability;
import net.jonko0493.computercartographer.block.ComputerizedCartographerBlock;
import net.jonko0493.computercartographer.block.ComputerizedCartographerBlockEntity;
import net.jonko0493.computercartographer.integration.BlueMapIntegration;
import net.jonko0493.computercartographer.integration.IMapIntegration;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModList;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.capabilities.RegisterCapabilitiesEvent;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Mod(ComputerCartographer.MOD_ID)
public class ComputerCartographer {
	public static final String MOD_ID = "computer_cartographer";
	public static final List<IMapIntegration> integrations = new ArrayList<>();
	public static final Logger Log = LoggerFactory.getLogger(MOD_ID);

	public static void log(String message) {
		Log.info(message);
	}

	public static void logWarning(String message) {
		Log.warn(message);
	}

	public static void logException(Exception e) {
		Log.error(e.getMessage());
		Log.error(String.join("\n", Arrays.stream(e.getStackTrace()).map(StackTraceElement::toString).toArray(String[]::new)));
	}

	public static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(MOD_ID);
	public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(MOD_ID);
	public static final DeferredRegister<BlockEntityType<?>> BLOCK_ENTITIES = DeferredRegister.create(Registries.BLOCK_ENTITY_TYPE, MOD_ID);

	public static final DeferredBlock<ComputerizedCartographerBlock> COMPUTERIZED_CARTOGRAPHER_BLOCK =
			BLOCKS.register("computerized_cartographer", () -> new ComputerizedCartographerBlock(BlockBehaviour.Properties.of().strength(1.3f)));
	public static final DeferredItem<BlockItem> COMPUTERIZED_CARTOGRAPHER_ITEM =
			ITEMS.registerSimpleBlockItem("computerized_cartographer", COMPUTERIZED_CARTOGRAPHER_BLOCK, new Item.Properties());
	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<ComputerizedCartographerBlockEntity>> COMPUTERIZED_CARTOGRAPHER_BLOCK_ENTITY =
			BLOCK_ENTITIES.register("computerized_cartographer_block_entity",
					() -> BlockEntityType.Builder.of(ComputerizedCartographerBlockEntity::new, COMPUTERIZED_CARTOGRAPHER_BLOCK.get()).build(null));

	public ComputerCartographer(IEventBus modEventBus) {
		BLOCKS.register(modEventBus);
		ITEMS.register(modEventBus);
		BLOCK_ENTITIES.register(modEventBus);
		modEventBus.addListener(ComputerCartographer::registerCapabilities);
		modEventBus.addListener(ComputerCartographer::buildCreativeTab);
		initIntegrations();
	}

	private static void registerCapabilities(RegisterCapabilitiesEvent event) {
		event.registerBlockEntity(PeripheralCapability.get(), COMPUTERIZED_CARTOGRAPHER_BLOCK_ENTITY.get(),
				(blockEntity, side) -> blockEntity.getPeripheral());
	}

	private static void buildCreativeTab(BuildCreativeModeTabContentsEvent event) {
		ResourceKey<CreativeModeTab> ccTab = ResourceKey.create(Registries.CREATIVE_MODE_TAB, ResourceLocation.parse("computercraft:tab"));
		if (event.getTabKey().equals(ccTab)) {
			event.accept(COMPUTERIZED_CARTOGRAPHER_ITEM.get());
		}
	}

	public static void initIntegrations() {
		log("Attempting to add computer cartographer integrations...");
		integrations.clear();
		// Dynmap, Pl3xMap and Squaremap have no NeoForge 1.21.1 builds, so only BlueMap is supported.
		if (ModList.get().isLoaded("bluemap")) {
			BlueMapIntegration blueMapIntegration = new BlueMapIntegration();
			if (blueMapIntegration.init()) {
				log("Registered BlueMap integration!");
				integrations.add(blueMapIntegration);
			}
		}
	}
}
