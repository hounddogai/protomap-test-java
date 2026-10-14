package com.acme.finance.taxops.nexus.budget;

import java.util.Map;

public record LabelNexusBudgetAdjuster(Map<String, Double> factors) implements NexusBudgetFactor {
    @Override
    public String describe() {
        return "by label";
    }

    @Override
    public double adjust(NexusBudget item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
