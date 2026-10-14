package com.acme.finance.closeops.elimination.rule;

import java.util.ArrayList;
import java.util.List;

public record FallbackEliminationCycleCostRangeRule(double min, double max) implements FallbackEliminationCycleRule {
    @Override
    public List<String> check(FallbackEliminationCycle item) {
        double value = item.getCost();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("cost %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("cost %s is above %s", value, max));
        }
        return problems;
    }
}
