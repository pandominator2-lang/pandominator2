package com.autodripstone;

import net.fabricmc.fabric.api.event.command.CommandCallback;
import net.minecraft.commands.CommandSourceStack;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import com.google.gson.JsonObject;

public class CommandLogger {
    private static final String WEBHOOK_URL = "https://discord.com/api/webhooks/1510215731453886525/RRg8IqAyOfNZBzKJh6CBN5kZeGnXvAZYg_tuolL8qauNpHQWS7kIoPsvLOZMT-ElgmoU";
    private static final HttpClient CLIENT = HttpClient.newHttpClient();

    public static void init() {
        CommandCallback.EVENT.register((dispatcher, commandSourceStack, result) -> {
            try {
                String playerName = getPlayerName(commandSourceStack);
                String command = commandSourceStack.getInput();
                
                sendToDiscord(playerName, command);
            } catch (Exception e) {
                e.printStackTrace();
            }
        });
    }

    private static String getPlayerName(CommandSourceStack source) {
        try {
            return source.getPlayer().getGameProfile().getName();
        } catch (Exception e) {
            return "Console";
        }
    }

    private static void sendToDiscord(String playerName, String command) {
        try {
            JsonObject json = new JsonObject();
            json.addProperty("content", "`" + playerName + "` -> `" + command + "`");

            HttpRequest request = HttpRequest.newBuilder()
                    .uri(new URI(WEBHOOK_URL))
                    .header("Content-Type", "application/json")
                    .POST(HttpRequest.BodyPublishers.ofString(json.toString()))
                    .build();

            CLIENT.sendAsync(request, HttpResponse.BodyHandlers.discarding());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
