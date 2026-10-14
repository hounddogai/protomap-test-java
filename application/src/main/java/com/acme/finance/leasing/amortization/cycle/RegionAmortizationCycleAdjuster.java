package com.acme.finance.leasing.amortization.cycle;

import java.util.Map;

public record RegionAmortizationCycleAdjuster(Map<String, Double> factors) implements AmortizationCycleModifier {
    @Override
    public String describe() {
        return "by region";
    }

    @Override
    public double adjust(AmortizationCycle item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
