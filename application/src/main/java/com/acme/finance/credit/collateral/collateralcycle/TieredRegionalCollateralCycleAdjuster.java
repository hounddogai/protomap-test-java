package com.acme.finance.credit.collateral.collateralcycle;

import java.util.List;

public record TieredRegionalCollateralCycleAdjuster(
        List<Double> bounds,
        List<Double> rates) implements RegionalCollateralCycleFactor {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(RegionalCollateralCycle item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
