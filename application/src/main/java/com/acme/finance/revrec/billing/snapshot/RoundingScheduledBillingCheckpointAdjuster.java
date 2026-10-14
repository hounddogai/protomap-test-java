package com.acme.finance.revrec.billing.snapshot;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingScheduledBillingCheckpointAdjuster(double step) implements ScheduledBillingCheckpointAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(ScheduledBillingCheckpoint item, double value) {
        return Numbers.roundTo(value, step);
    }
}
