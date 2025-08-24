package com.Discord.DiscordBot.Z_Units;

import com.Discord.DiscordBot.Units.Question;

import static com.Discord.DiscordBot.Units.QuestionBank.unit7Questions;

public class Unit7 {

    public static int numUnit7Questions;

    public static void initializeUnit7Questions() {

        numUnit7Questions = unit7Questions.size();
        System.out.printf("There are %d questions in unit 7%n", numUnit7Questions);

    }

}
