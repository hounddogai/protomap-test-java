package com.acme.finance.credit.collateral.bundle;

import java.util.Map;

public record UnitPrimaryCollateralMetricAdjuster(Map<String, Double> factors) implements PrimaryCollateralMetricStep {
    @Override
    public String describe() {
        return "by unit";
    }

    @Override
    public double adjust(PrimaryCollateralMetric item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
