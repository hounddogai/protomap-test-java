package com.acme.finance.cashmgmt.pool.milestone;

import java.util.ArrayList;
import java.util.List;

public record PoolScoreTenorDaysRangeRule(int min, int max) implements PoolScoreRule {
    @Override
    public List<String> check(PoolScore item) {
        int value = item.getTenorDays();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("tenor days %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("tenor days %s is above %s", value, max));
        }
        return problems;
    }
}
