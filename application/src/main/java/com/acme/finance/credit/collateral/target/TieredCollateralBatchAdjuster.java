package com.acme.finance.credit.collateral.target;

import java.util.List;

public record TieredCollateralBatchAdjuster(List<Double> bounds, List<Double> rates) implements CollateralBatchFactor {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(CollateralBatch item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
