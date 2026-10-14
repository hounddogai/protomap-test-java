package com.acme.finance.closeops.periodclose.tier;

import java.util.List;

public record TieredManualPeriodCloseTierAdjuster(
        List<Double> bounds,
        List<Double> rates) implements ManualPeriodCloseTierModifier {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(ManualPeriodCloseTier item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
