package com.acme.finance.closeops.elimination.threshold;

import java.util.ArrayList;
import java.util.List;

public record EliminationThresholdQuantityRangeRule(int min, int max) implements EliminationThresholdRule {
    @Override
    public List<String> check(EliminationThreshold item) {
        int value = item.getQuantity();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("quantity %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("quantity %s is above %s", value, max));
        }
        return problems;
    }
}
