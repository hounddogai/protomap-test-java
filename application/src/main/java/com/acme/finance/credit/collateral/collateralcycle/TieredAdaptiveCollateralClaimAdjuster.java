package com.acme.finance.credit.collateral.collateralcycle;

import java.util.List;

public record TieredAdaptiveCollateralClaimAdjuster(
        List<Double> bounds,
        List<Double> rates) implements AdaptiveCollateralClaimFactor {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(AdaptiveCollateralClaim item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
