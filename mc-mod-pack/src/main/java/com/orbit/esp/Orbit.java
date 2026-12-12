/**
 * 
 */

package com.orbit.esp;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.entity.event.v1.ServerLivingEntityEvents;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerPlayer;
// import net.minecraft.network.chat.Component;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**==============================================================*
 *                                                               *
 *===============================================================*/

public class Orbit implements ModInitializer {

	public static final String MOD_ID = "orbit";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);
	public RemoteConnection ESP_CONN;

	@Override
	public void onInitialize() {
		/** This code runs as soon as Minecraft is in a mod-load-ready state.
		 * However, some things (like resources) may still be uninitialized.
		 */

		ESP_CONN = new RemoteConnection();

		/**==============================================================*
 		 *                      REGISTER GAME EVENTS                     *
 		 *===============================================================*/

		ServerLivingEntityEvents.AFTER_DAMAGE.register((entity, source, baseDamageTaken, damageTaken, blocked) -> {
			if (entity instanceof ServerPlayer player) {
				// player.sendSystemMessage(Component.literal(
				// 	String.format("You took %.1f damage (%.1f hearts) from %s",
				// 		damageTaken, damageTaken / 2f, source.getMsgId())
				// ));
				ESP_CONN.send(
					String.format("%s took %.1f damage from %s!", 
						player.getName().getString(), damageTaken, source.getMsgId()));
			}
		});
	}

	public static Identifier id(String path) {
		return Identifier.fromNamespaceAndPath(MOD_ID, path);
	}
}
