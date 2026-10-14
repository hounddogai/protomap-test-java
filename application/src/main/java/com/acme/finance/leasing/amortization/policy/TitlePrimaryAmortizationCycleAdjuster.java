package com.acme.finance.leasing.amortization.policy;

import java.util.Map;

public record TitlePrimaryAmortizationCycleAdjuster(
        Map<String, Double> factors) implements PrimaryAmortizationCycleFactor {
    @Override
    public String describe() {
        return "by title";
    }

    @Override
    public double adjust(PrimaryAmortizationCycle item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
