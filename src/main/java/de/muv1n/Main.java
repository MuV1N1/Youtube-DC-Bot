package de.muv1n;

import io.github.cdimascio.dotenv.Dotenv;
import net.dv8tion.jda.api.JDA;
import net.dv8tion.jda.api.JDABuilder;
import net.dv8tion.jda.api.entities.Activity;

public class Main {

    private static JDA jda;

    static void main() {
        String token = Dotenv.load().get("DISCORD_BOT_TOKEN");
        start(token);
    }

    static void start(String token){
        try{
            jda = JDABuilder.createDefault(token)
                    .setActivity(Activity.playing("with sdaads code"))
                    .build()
                    .awaitReady();
        } catch (Exception e){
            jda = null;
            e.printStackTrace();
        }
    }
}
