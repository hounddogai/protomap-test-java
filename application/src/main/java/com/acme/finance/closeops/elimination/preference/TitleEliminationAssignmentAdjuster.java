package com.acme.finance.closeops.elimination.preference;

import java.util.Map;

public record TitleEliminationAssignmentAdjuster(Map<String, Double> factors) implements EliminationAssignmentAdjuster {
    @Override
    public String describe() {
        return "by title";
    }

    @Override
    public double adjust(EliminationAssignment item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
