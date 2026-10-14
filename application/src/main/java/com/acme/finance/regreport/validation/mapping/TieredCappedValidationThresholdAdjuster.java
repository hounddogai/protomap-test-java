package com.acme.finance.regreport.validation.mapping;

import java.util.List;

public record TieredCappedValidationThresholdAdjuster(
        List<Double> bounds,
        List<Double> rates) implements CappedValidationThresholdStep {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(CappedValidationThreshold item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
