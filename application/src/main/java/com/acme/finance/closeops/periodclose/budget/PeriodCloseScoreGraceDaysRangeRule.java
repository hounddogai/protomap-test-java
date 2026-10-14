package com.acme.finance.closeops.periodclose.budget;

import java.util.ArrayList;
import java.util.List;

public record PeriodCloseScoreGraceDaysRangeRule(int min, int max) implements PeriodCloseScoreRule {
    @Override
    public List<String> check(PeriodCloseScore item) {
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
