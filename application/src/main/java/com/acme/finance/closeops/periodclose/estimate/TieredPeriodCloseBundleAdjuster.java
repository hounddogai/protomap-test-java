package com.acme.finance.closeops.periodclose.estimate;

import java.util.List;

public record TieredPeriodCloseBundleAdjuster(
        List<Double> bounds,
        List<Double> rates) implements PeriodCloseBundleModifier {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(PeriodCloseBundle item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
