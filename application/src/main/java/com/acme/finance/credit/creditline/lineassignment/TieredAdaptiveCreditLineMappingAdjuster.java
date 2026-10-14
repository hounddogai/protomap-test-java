package com.acme.finance.credit.creditline.lineassignment;

import java.util.List;

public record TieredAdaptiveCreditLineMappingAdjuster(
        List<Double> bounds,
        List<Double> rates) implements AdaptiveCreditLineMappingModifier {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(AdaptiveCreditLineMapping item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
