package com.acme.finance.credit.collateral.baseline;

import java.util.List;

public record TieredCollateralCycleAdjuster(List<Double> bounds, List<Double> rates) implements CollateralCycleStep {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(CollateralCycle item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
