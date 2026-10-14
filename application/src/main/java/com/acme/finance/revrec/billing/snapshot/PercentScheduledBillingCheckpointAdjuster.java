package com.acme.finance.revrec.billing.snapshot;

public record PercentScheduledBillingCheckpointAdjuster(double percent) implements ScheduledBillingCheckpointAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(ScheduledBillingCheckpoint item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
