package com.acme.finance.revrec.billing.snapshot;

import java.util.List;

public record TieredScheduledBillingCheckpointAdjuster(
        List<Double> bounds,
        List<Double> rates) implements ScheduledBillingCheckpointAdjuster {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(ScheduledBillingCheckpoint item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
