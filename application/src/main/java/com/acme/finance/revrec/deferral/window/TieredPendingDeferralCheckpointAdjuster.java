package com.acme.finance.revrec.deferral.window;

import java.util.List;

public record TieredPendingDeferralCheckpointAdjuster(
        List<Double> bounds,
        List<Double> rates) implements PendingDeferralCheckpointAdjuster {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(PendingDeferralCheckpoint item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
