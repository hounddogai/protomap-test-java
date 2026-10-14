package com.acme.finance.leasing.remeasurement.proposal;

import java.util.List;

public record TieredRemeasurementTemplateAdjuster(
        List<Double> bounds,
        List<Double> rates) implements RemeasurementTemplateModifier {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(RemeasurementTemplate item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
