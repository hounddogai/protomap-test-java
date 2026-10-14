package com.acme.finance.closeops.elimination.entry;

import java.util.ArrayList;
import java.util.List;

public record EliminationAdjustmentUpdatedAtRangeRule(int min, int max) implements EliminationAdjustmentRule {
    @Override
    public List<String> check(EliminationAdjustment item) {
        int value = item.getUpdatedAt();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("updated at %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("updated at %s is above %s", value, max));
        }
        return problems;
    }
}
