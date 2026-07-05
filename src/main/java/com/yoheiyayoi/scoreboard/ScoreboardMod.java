package com.yoheiyayoi.scoreboard;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerLifecycleEvents;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.minecraft.network.chat.Component;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.ServerScoreboard;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.scores.Objective;
import net.minecraft.world.scores.DisplaySlot;
import net.minecraft.world.scores.criteria.ObjectiveCriteria;

public class ScoreboardMod implements ModInitializer {
    private Objective sidebarObjective;

    @Override
    public void onInitialize() {
        ServerLifecycleEvents.SERVER_STARTED.register(this::setupScoreboard);
        ServerTickEvents.END_SERVER_TICK.register(this::updateScoreboard);
    }

    private void setupScoreboard(MinecraftServer server) {
        ServerScoreboard scoreboard = server.getScoreboard();

        sidebarObjective = scoreboard.getObjective("myboard");
        if (sidebarObjective == null) {
            sidebarObjective = scoreboard.addObjective(
                    "myboard",
                    ObjectiveCriteria.DUMMY,
                    Component.literal("§b§lMY SERVER"),
                    ObjectiveCriteria.RenderType.INTEGER,
                    false,
                    null
            );
        }

        scoreboard.setDisplayObjective(DisplaySlot.SIDEBAR, sidebarObjective);
    }

    private void updateScoreboard(MinecraftServer server) {
        if (server.getTickCount() % 20 != 0) return;

        for (ServerPlayer player : server.getPlayerList().getPlayers()) {
            // update per-player values here
        }
    }
}