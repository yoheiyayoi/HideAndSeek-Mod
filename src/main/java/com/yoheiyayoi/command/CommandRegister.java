package com.yoheiyayoi.command;

import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.minecraft.commands.Commands;
import net.minecraft.network.chat.Component;

public class CommandRegister {
    public static void register() {
        // bro api is not the same with 1.21.11 i gonna get a headache
        CommandRegistrationCallback.EVENT.register((dispatcher, registryAccess, environment) -> {
            dispatcher.register(Commands.literal("hideandseek")
                    .requires(source -> source.hasPermission(2))
                    .then(Commands.literal("test")
                            .executes(context -> {
                                context.getSource().sendSuccess(() -> Component.literal("hello world!"), false);
                                return 1;
                            })
                    )
            );
        });
    }
}
