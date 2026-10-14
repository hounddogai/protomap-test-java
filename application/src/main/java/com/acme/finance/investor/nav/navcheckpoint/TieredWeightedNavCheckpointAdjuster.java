package com.acme.finance.investor.nav.navcheckpoint;

import java.util.List;

public record TieredWeightedNavCheckpointAdjuster(
        List<Double> bounds,
        List<Double> rates) implements WeightedNavCheckpointStep {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(WeightedNavCheckpoint item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
