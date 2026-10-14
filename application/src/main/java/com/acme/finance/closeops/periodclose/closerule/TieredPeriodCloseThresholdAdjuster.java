package com.acme.finance.closeops.periodclose.closerule;

import java.util.List;

public record TieredPeriodCloseThresholdAdjuster(
        List<Double> bounds,
        List<Double> rates) implements PeriodCloseThresholdModifier {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(PeriodCloseThreshold item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
