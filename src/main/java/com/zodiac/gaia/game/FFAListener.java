package com.zodiac.gaia.game;

import com.hypixel.hytale.component.ArchetypeChunk;
import com.hypixel.hytale.component.CommandBuffer;
import com.hypixel.hytale.component.Store;
import com.hypixel.hytale.component.query.Query;
import com.hypixel.hytale.component.system.EntityEventSystem;
import com.hypixel.hytale.server.core.chat.Message;
import com.hypixel.hytale.server.core.entity.entities.Player;
import com.hypixel.hytale.server.core.event.events.ecs.BreakBlockEvent;
import com.hypixel.hytale.server.core.event.events.ecs.PlaceBlockEvent;
import com.hypixel.hytale.server.core.event.events.player.PlayerReadyEvent;
import com.hypixel.hytale.server.core.inventory.ItemStack;
import com.hypixel.hytale.server.core.universe.world.World; // Import du Monde
import com.hypixel.hytale.server.core.universe.world.storage.EntityStore;
import com.zodiac.gaia.Gaia;

public class FFAListener {

    private final Gaia plugin;

    public FFAListener(Gaia plugin) {
        this.plugin = plugin;
    }

    // --- KIT ---
    public void onPlayerJoin(PlayerReadyEvent event) {
        event.getPlayer().sendMessage(Message.parse("§6Bienvenue sur le FFA !"));
        try {
            var inv = event.getPlayer().getInventory();
            inv.clear();
            inv.getHotbar().addItemStack(new ItemStack("hytale:iron_sword", 1));
            inv.getArmor().addItemStack(new ItemStack("hytale:iron_helmet", 1));
            inv.getHotbar().addItemStack(new ItemStack("hytale:cooked_beef", 25));
        } catch (Exception e) {}
    }

    // --- SYSTEME DE CASSE ---
    public static class BreakSystem extends EntityEventSystem<EntityStore, BreakBlockEvent> {

        // On stocke le monde ici
        private final World world;

        // On demande le monde à la création
        public BreakSystem(World world) {
            super(BreakBlockEvent.class);
            this.world = world;
        }

        @Override
        public Query getQuery() {
            return null;
        }

        @Override
        public void handle(int entityId, ArchetypeChunk chunk, Store store, CommandBuffer buffer, BreakBlockEvent event) {
            // SOLUTION ULTIME : On utilise le monde qu'on a stocké
            var entity = this.world.getEntity(entityId);

            if (entity instanceof Player) {
                Player player = (Player) entity;
                if (!player.getGameMode().isCreative()) {
                    event.setCancelled(true);
                }
            }
        }
    }

    // --- SYSTEME DE POSE ---
    public static class PlaceSystem extends EntityEventSystem<EntityStore, PlaceBlockEvent> {

        private final World world;

        public PlaceSystem(World world) {
            super(PlaceBlockEvent.class);
            this.world = world;
        }

        @Override
        public Query getQuery() {
            return null;
        }

        @Override
        public void handle(int entityId, ArchetypeChunk chunk, Store store, CommandBuffer buffer, PlaceBlockEvent event) {
            var entity = this.world.getEntity(entityId);

            if (entity instanceof Player) {
                Player player = (Player) entity;
                if (!player.getGameMode().isCreative()) {
                    event.setCancelled(true);
                }
            }
        }
    }
}