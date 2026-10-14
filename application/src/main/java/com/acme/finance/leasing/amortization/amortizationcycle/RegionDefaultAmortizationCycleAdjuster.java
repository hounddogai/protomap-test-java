package com.acme.finance.leasing.amortization.amortizationcycle;

import java.util.Map;

public record RegionDefaultAmortizationCycleAdjuster(
        Map<String, Double> factors) implements DefaultAmortizationCycleStep {
    @Override
    public String describe() {
        return "by region";
    }

    @Override
    public double adjust(DefaultAmortizationCycle item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
