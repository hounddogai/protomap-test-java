package com.acme.finance.investor.distribution.snapshot;

import java.util.Map;

public record NameTieredDistributionBudgetAdjuster(
        Map<String, Double> factors) implements TieredDistributionBudgetAdjuster {
    @Override
    public String describe() {
        return "by name";
    }

    @Override
    public double adjust(TieredDistributionBudget item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
