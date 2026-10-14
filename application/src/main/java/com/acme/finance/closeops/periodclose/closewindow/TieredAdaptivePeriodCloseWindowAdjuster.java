package com.acme.finance.closeops.periodclose.closewindow;

import java.util.List;

public record TieredAdaptivePeriodCloseWindowAdjuster(
        List<Double> bounds,
        List<Double> rates) implements AdaptivePeriodCloseWindowModifier {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(AdaptivePeriodCloseWindow item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
