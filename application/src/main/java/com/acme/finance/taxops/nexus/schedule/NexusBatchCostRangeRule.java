package com.acme.finance.taxops.nexus.schedule;

import java.util.ArrayList;
import java.util.List;

public record NexusBatchCostRangeRule(double min, double max) implements NexusBatchRule {
    @Override
    public List<String> check(NexusBatch item) {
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
