package com.acme.finance.cashmgmt.sweep.score;

import java.util.Map;

public record SourceSweepBudgetAdjuster(Map<String, Double> factors) implements SweepBudgetModifier {
    @Override
    public String describe() {
        return "by source";
    }

    @Override
    public double adjust(SweepBudget item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
