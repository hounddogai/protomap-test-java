package com.acme.finance.revrec.billing.snapshot;

public record MinimumScheduledBillingCheckpointAdjuster(double minimum) implements ScheduledBillingCheckpointAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(ScheduledBillingCheckpoint item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
