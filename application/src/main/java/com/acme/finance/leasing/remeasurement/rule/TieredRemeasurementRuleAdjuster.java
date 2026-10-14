package com.acme.finance.leasing.remeasurement.rule;

import java.util.List;

public record TieredRemeasurementRuleAdjuster(
        List<Double> bounds,
        List<Double> rates) implements RemeasurementRuleFactor {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(RemeasurementRule item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
