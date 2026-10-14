package com.acme.finance.credit.limitbreach.tieredbreachsnapshot;

import java.util.List;

public record TieredPrimaryLimitBreachSnapshotAdjuster(
        List<Double> bounds,
        List<Double> rates) implements PrimaryLimitBreachSnapshotModifier {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(PrimaryLimitBreachSnapshot item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
