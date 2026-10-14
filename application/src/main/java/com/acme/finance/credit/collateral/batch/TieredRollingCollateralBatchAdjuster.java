package com.acme.finance.credit.collateral.batch;

import java.util.List;

public record TieredRollingCollateralBatchAdjuster(
        List<Double> bounds,
        List<Double> rates) implements RollingCollateralBatchAdjuster {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(RollingCollateralBatch item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
