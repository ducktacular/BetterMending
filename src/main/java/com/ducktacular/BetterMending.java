package com.ducktacular;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.item.v1.DefaultItemComponentEvents;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.Items;
import net.minecraft.core.HolderSet;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.item.enchantment.Repairable;

import java.util.Set;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class BetterMending implements ModInitializer {
	public static final String MOD_ID = "duck-bettermending";

	// This logger is used to write text to the console and the log file.
	// It is considered best practice to use your mod id as the logger's name.
	// That way, it's clear which mod wrote info, warnings, and errors.
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		DefaultItemComponentEvents.MODIFY.register(context -> {
			context.modify(Items.TRIDENT, builder -> {
				builder.set(
					DataComponents.REPAIRABLE,
					new Repairable(HolderSet.direct(BuiltInRegistries.ITEM.wrapAsHolder(Items.PRISMARINE_SHARD)))
				);
			});
		});

		DefaultItemComponentEvents.MODIFY.register(context -> {
			context.modify(Items.SHEARS, builder -> {
				builder.set(
					DataComponents.REPAIRABLE,
					new Repairable(HolderSet.direct(BuiltInRegistries.ITEM.wrapAsHolder(Items.IRON_INGOT)))
				);
			});
		});

		DefaultItemComponentEvents.MODIFY.register(context -> {
			context.modify(Items.FLINT_AND_STEEL, builder -> {
				builder.set(
					DataComponents.REPAIRABLE,
					new Repairable(HolderSet.direct(BuiltInRegistries.ITEM.wrapAsHolder(Items.IRON_INGOT)))
				);
			});
		});

		DefaultItemComponentEvents.MODIFY.register(context -> {
			context.modify(Items.BRUSH, builder -> {
				builder.set(
					DataComponents.REPAIRABLE,
					new Repairable(HolderSet.direct(BuiltInRegistries.ITEM.wrapAsHolder(Items.COPPER_INGOT)))
				);
			});
		});

		DefaultItemComponentEvents.MODIFY.register(context -> {
			context.modify(
				Set.of(
					Items.FISHING_ROD,
					Items.CARROT_ON_A_STICK,
					Items.WARPED_FUNGUS_ON_A_STICK,
					Items.BOW,
					Items.CROSSBOW
				)::contains,
				(builder, item) -> {
					builder.set(
						DataComponents.REPAIRABLE,
						new Repairable(HolderSet.direct(
							BuiltInRegistries.ITEM.wrapAsHolder(Items.STRING)
						))
					);
				}
			);
		});

		DefaultItemComponentEvents.MODIFY.register(context -> {
			context.modify(
				Set.of(
					Items.NETHERITE_SWORD,
					Items.NETHERITE_PICKAXE,
					Items.NETHERITE_AXE,
					Items.NETHERITE_SHOVEL,
					Items.NETHERITE_HOE,
					Items.NETHERITE_SPEAR,
					Items.NETHERITE_HELMET,
					Items.NETHERITE_CHESTPLATE,
					Items.NETHERITE_LEGGINGS,
					Items.NETHERITE_BOOTS
				)::contains,
				(builder, item) -> {
					builder.set(
						DataComponents.REPAIRABLE,
						new Repairable(HolderSet.direct(
							BuiltInRegistries.ITEM.wrapAsHolder(Items.DIAMOND),
							BuiltInRegistries.ITEM.wrapAsHolder(Items.NETHERITE_INGOT)
						))
					);
				}
			);
		});
	}

	public static Identifier id(String path) {
		return Identifier.fromNamespaceAndPath(MOD_ID, path);
	}
}
