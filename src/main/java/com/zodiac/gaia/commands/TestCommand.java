package com.zodiac.gaia.commands;

import com.hypixel.hytale.server.core.Message;
import com.hypixel.hytale.server.core.command.system.AbstractCommand;
import com.hypixel.hytale.server.core.command.system.CommandContext;
import java.util.concurrent.CompletableFuture;

public class TestCommand extends AbstractCommand {

    public TestCommand() {
        // Constructeur simple : nom et description
        super("test", "Repond pong au joueur");
    }

    @Override
    protected CompletableFuture<Void> execute(CommandContext context) {
        // Utilisation de context.sender().sendMessage comme dans l'exemple doc
        context.sender().sendMessage(Message.parse("§aPong ! Le plugin Gaia est actif."));

        // La doc suggère de retourner null si l'action est finie
        return null;
    }
}