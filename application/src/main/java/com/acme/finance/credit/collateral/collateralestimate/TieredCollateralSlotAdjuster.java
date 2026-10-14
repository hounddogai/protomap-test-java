package com.acme.finance.credit.collateral.collateralestimate;

import java.util.List;

public record TieredCollateralSlotAdjuster(List<Double> bounds, List<Double> rates) implements CollateralSlotAdjuster {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(CollateralSlot item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
