package com.acme.finance.credit.collateral.threshold;

import java.util.List;

public record TieredPendingCollateralMetricAdjuster(
        List<Double> bounds,
        List<Double> rates) implements PendingCollateralMetricStep {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(PendingCollateralMetric item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
