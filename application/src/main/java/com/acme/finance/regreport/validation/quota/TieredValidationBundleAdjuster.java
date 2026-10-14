package com.acme.finance.regreport.validation.quota;

import java.util.List;

public record TieredValidationBundleAdjuster(
        List<Double> bounds,
        List<Double> rates) implements ValidationBundleModifier {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(ValidationBundle item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
