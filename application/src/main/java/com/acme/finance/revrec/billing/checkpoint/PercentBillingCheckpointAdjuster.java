package com.acme.finance.revrec.billing.checkpoint;

public record PercentBillingCheckpointAdjuster(double percent) implements BillingCheckpointStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(BillingCheckpoint item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
