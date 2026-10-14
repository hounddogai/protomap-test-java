package com.acme.finance.credit.collateral.recorditem;

import java.util.List;

public record TieredCollateralThresholdAdjuster(
        List<Double> bounds,
        List<Double> rates) implements CollateralThresholdAdjuster {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(CollateralThreshold item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
