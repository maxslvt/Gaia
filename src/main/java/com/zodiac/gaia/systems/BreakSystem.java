package com.zodiac.gaia.systems;

import com.hypixel.hytale.component.ArchetypeChunk;
import com.hypixel.hytale.component.CommandBuffer;
import com.hypixel.hytale.component.Store;
import com.hypixel.hytale.component.query.Query; // Import Indispensable
import com.hypixel.hytale.component.system.EntityEventSystem;
import com.hypixel.hytale.server.core.entity.entities.Player;
import com.hypixel.hytale.server.core.event.events.ecs.BreakBlockEvent;
import com.hypixel.hytale.server.core.universe.world.storage.EntityStore;

public class BreakSystem extends EntityEventSystem<EntityStore, BreakBlockEvent> {

    public BreakSystem() {
        super(BreakBlockEvent.class, EntityStore.class);
    }

    // C'EST CETTE MÉTHODE QUI MANQUAIT
    @Override
    public Query getQuery() {
        // On retourne une Query vide pour dire "Surveille n'importe quelle entité"
        return new Query();
    }

    @Override
    public void handle(int entityId, ArchetypeChunk chunk, Store store, CommandBuffer buffer, BreakBlockEvent event) {
        // On cast le store pour récupérer la méthode .get()
        var entity = ((EntityStore) store).get(entityId);

        if (entity instanceof Player) {
            Player player = (Player) entity;

            // Si le joueur n'est pas en créatif, on annule
            if (!player.getGameMode().isCreative()) {
                event.setCancelled(true);
            }
        }
    }
}