package com.acme.finance.cashmgmt.pool.threshold;

import java.util.ArrayList;
import java.util.List;

public record TieredPoolBudgetDurationMinutesRangeRule(int min, int max) implements TieredPoolBudgetRule {
    @Override
    public List<String> check(TieredPoolBudget item) {
        int value = item.getDurationMinutes();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("duration minutes %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("duration minutes %s is above %s", value, max));
        }
        return problems;
    }
}
