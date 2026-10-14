package com.acme.finance.regreport.validation.rollup;

import java.util.List;

public record TieredValidationThresholdAdjuster(
        List<Double> bounds,
        List<Double> rates) implements ValidationThresholdModifier {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(ValidationThreshold item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
