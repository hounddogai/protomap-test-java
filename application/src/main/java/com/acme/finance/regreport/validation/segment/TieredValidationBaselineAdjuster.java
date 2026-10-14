package com.acme.finance.regreport.validation.segment;

import java.util.List;

public record TieredValidationBaselineAdjuster(
        List<Double> bounds,
        List<Double> rates) implements ValidationBaselineStep {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(ValidationBaseline item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
