package com.acme.finance.taxops.nexus.score;

import java.util.ArrayList;
import java.util.List;

public record NexusScoreWindowDaysRangeRule(int min, int max) implements NexusScoreRule {
    @Override
    public List<String> check(NexusScore item) {
        int value = item.getWindowDays();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("window days %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("window days %s is above %s", value, max));
        }
        return problems;
    }
}
