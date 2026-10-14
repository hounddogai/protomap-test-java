package com.acme.finance.closeops.elimination.preference;

import java.util.ArrayList;
import java.util.List;

public record FallbackEliminationBatchCapacityRangeRule(int min, int max) implements FallbackEliminationBatchRule {
    @Override
    public List<String> check(FallbackEliminationBatch item) {
        int value = item.getCapacity();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("capacity %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("capacity %s is above %s", value, max));
        }
        return problems;
    }
}
