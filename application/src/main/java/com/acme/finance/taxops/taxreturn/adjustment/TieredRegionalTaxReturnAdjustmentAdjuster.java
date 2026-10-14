package com.acme.finance.taxops.taxreturn.adjustment;

import java.util.List;

public record TieredRegionalTaxReturnAdjustmentAdjuster(
        List<Double> bounds,
        List<Double> rates) implements RegionalTaxReturnAdjustmentModifier {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(RegionalTaxReturnAdjustment item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
