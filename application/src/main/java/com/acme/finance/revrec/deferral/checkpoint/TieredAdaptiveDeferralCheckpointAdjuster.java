package com.acme.finance.revrec.deferral.checkpoint;

import java.util.List;

public record TieredAdaptiveDeferralCheckpointAdjuster(
        List<Double> bounds,
        List<Double> rates) implements AdaptiveDeferralCheckpointAdjuster {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(AdaptiveDeferralCheckpoint item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
