package com.Discord.DiscordBot.Z_Units;

import com.Discord.DiscordBot.Units.Question;

import static com.Discord.DiscordBot.Units.QuestionBank.unit8Questions;

public class Unit8 {

    public static int numUnit8Questions;

    public static void initializeUnit8Questions() {

        numUnit8Questions = unit8Questions.size();
        System.out.printf("There are %d questions in unit 8%n", numUnit8Questions);

    }

}
