package com.acme.finance.investor.distribution.adjustment;

import java.util.Map;

public record UnitDistributionBundleAdjuster(Map<String, Double> factors) implements DistributionBundleStep {
    @Override
    public String describe() {
        return "by unit";
    }

    @Override
    public double adjust(DistributionBundle item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
