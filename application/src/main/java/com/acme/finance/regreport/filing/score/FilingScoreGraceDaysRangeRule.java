package com.acme.finance.regreport.filing.score;

import java.util.ArrayList;
import java.util.List;

public record FilingScoreGraceDaysRangeRule(int min, int max) implements FilingScoreRule {
    @Override
    public List<String> check(FilingScore item) {
        int value = item.getGraceDays();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("grace days %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("grace days %s is above %s", value, max));
        }
        return problems;
    }
}
