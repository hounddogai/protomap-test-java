package com.acme.finance.regreport.validation.rollup;

import java.util.List;

public record TieredRegionalValidationTargetAdjuster(
        List<Double> bounds,
        List<Double> rates) implements RegionalValidationTargetStep {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(RegionalValidationTarget item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
