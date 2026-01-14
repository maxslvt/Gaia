package com.zodiac.gaia;

import com.hypixel.hytale.server.core.event.events.ecs.BreakBlockEvent;
import com.hypixel.hytale.server.core.event.events.ecs.PlaceBlockEvent;
import com.hypixel.hytale.server.core.event.events.player.PlayerReadyEvent;
import com.hypixel.hytale.server.core.plugin.JavaPlugin;
import com.hypixel.hytale.server.core.plugin.JavaPluginInit;
import com.hypixel.hytale.server.core.universe.world.events.AddWorldEvent;
import com.zodiac.gaia.game.FFAListener;
import com.zodiac.gaia.systems.BreakSystem;
import com.zodiac.gaia.systems.PlaceSystem;

public class Gaia extends JavaPlugin {

    public boolean protectionEnabled = true;

    public Gaia(JavaPluginInit init) {
        super(init);
    }

//    public void onJoin(PlayerReadyEvent event) {
//        event.getPlayer().sendMessage(Message.raw("Hello"));
//    }

    @Override
    public void start() {
        FFAListener listener = new FFAListener(this);

        // 1. Kit
        this.getEventRegistry().registerGlobal(PlayerReadyEvent.class, listener::onPlayerJoin);

        // 2. Protection (Injection des systèmes)
        this.getEventRegistry().registerGlobal(AddWorldEvent.class, event -> {
            var sysManager = event.getWorld().getSystemManager();

            // On ajoute les classes qu'on vient de créer
            sysManager.addSystem(new BreakSystem());
            sysManager.addSystem(new PlaceSystem());

            this.getLogger().info("Sécurité activée sur : " + event.getWorld().getName());
        });
    }

 //DeathSystems.OnDeathSystem --> onDeath
    public void stop() {
        this.getLogger().atInfo().log("Gaia FFA : Arrêt.");
    }
}