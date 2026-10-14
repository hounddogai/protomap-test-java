package com.acme.finance.credit.limitbreach.milestone;

import java.util.List;

public record TieredPrimaryLimitBreachCheckpointAdjuster(
        List<Double> bounds,
        List<Double> rates) implements PrimaryLimitBreachCheckpointFactor {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(PrimaryLimitBreachCheckpoint item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
