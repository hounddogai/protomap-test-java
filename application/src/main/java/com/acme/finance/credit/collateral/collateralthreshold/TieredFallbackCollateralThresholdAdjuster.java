package com.acme.finance.credit.collateral.collateralthreshold;

import java.util.List;

public record TieredFallbackCollateralThresholdAdjuster(
        List<Double> bounds,
        List<Double> rates) implements FallbackCollateralThresholdStep {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(FallbackCollateralThreshold item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
