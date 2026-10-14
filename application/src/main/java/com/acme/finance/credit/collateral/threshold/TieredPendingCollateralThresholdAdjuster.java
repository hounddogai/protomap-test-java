package com.acme.finance.credit.collateral.threshold;

import java.util.List;

public record TieredPendingCollateralThresholdAdjuster(
        List<Double> bounds,
        List<Double> rates) implements PendingCollateralThresholdModifier {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(PendingCollateralThreshold item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
