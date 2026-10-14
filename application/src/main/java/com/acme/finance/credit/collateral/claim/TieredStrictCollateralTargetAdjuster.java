package com.acme.finance.credit.collateral.claim;

import java.util.List;

public record TieredStrictCollateralTargetAdjuster(
        List<Double> bounds,
        List<Double> rates) implements StrictCollateralTargetModifier {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(StrictCollateralTarget item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
