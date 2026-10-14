package com.acme.finance.leasing.amortization.policy;

import java.util.Map;

public record UnitRegionalAmortizationProfileAdjuster(
        Map<String, Double> factors) implements RegionalAmortizationProfileModifier {
    @Override
    public String describe() {
        return "by unit";
    }

    @Override
    public double adjust(RegionalAmortizationProfile item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
