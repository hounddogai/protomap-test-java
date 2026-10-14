package com.acme.finance.taxops.filing.cycle;

import java.util.ArrayList;
import java.util.List;

public record FilingCycleGraceDaysRangeRule(int min, int max) implements FilingCycleRule {
    @Override
    public List<String> check(FilingCycle item) {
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
