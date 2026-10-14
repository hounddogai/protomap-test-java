package com.acme.finance.credit.collateral.bundle;

import java.util.List;

public record TieredPrimaryCollateralMetricAdjuster(
        List<Double> bounds,
        List<Double> rates) implements PrimaryCollateralMetricStep {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(PrimaryCollateralMetric item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
