package com.zodiac.gaia.systems;

import com.hypixel.hytale.component.ArchetypeChunk;
import com.hypixel.hytale.component.CommandBuffer;
import com.hypixel.hytale.component.system.EntityEventSystem;
import com.hypixel.hytale.server.core.entity.entities.Player;
import com.hypixel.hytale.server.core.event.events.ecs.PlaceBlockEvent;
import com.hypixel.hytale.server.core.universe.world.storage.EntityStore;

public class PlaceSystem extends EntityEventSystem<EntityStore, PlaceBlockEvent> {

    public PlaceSystem() {
        super(PlaceBlockEvent.class, EntityStore.class);
    }

    @Override
    protected void handle(int entityId, ArchetypeChunk chunk, EntityStore store, CommandBuffer buffer, PlaceBlockEvent event) {
        var entity = store.get(entityId);

        if (entity instanceof Player) {
            Player player = (Player) entity;
            if (!player.getGameMode().isCreative()) {
                event.setCancelled(true);
            }
        }
    }
}