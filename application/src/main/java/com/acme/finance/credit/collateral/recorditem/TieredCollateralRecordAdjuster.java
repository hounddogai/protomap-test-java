package com.acme.finance.credit.collateral.recorditem;

import java.util.List;

public record TieredCollateralRecordAdjuster(List<Double> bounds, List<Double> rates) implements CollateralRecordStep {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(CollateralRecord item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
