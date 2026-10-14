package com.acme.finance.investor.distribution.profile;

import java.util.List;

public record TieredAdaptiveDistributionCheckpointAdjuster(
        List<Double> bounds,
        List<Double> rates) implements AdaptiveDistributionCheckpointStep {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(AdaptiveDistributionCheckpoint item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
