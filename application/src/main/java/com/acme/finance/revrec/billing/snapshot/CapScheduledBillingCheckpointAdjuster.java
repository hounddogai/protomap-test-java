package com.acme.finance.revrec.billing.snapshot;

public record CapScheduledBillingCheckpointAdjuster(double cap) implements ScheduledBillingCheckpointAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(ScheduledBillingCheckpoint item, double value) {
        return Math.min(value, cap);
    }
}
