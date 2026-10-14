package com.acme.finance.revrec.billing.window;

public record PercentBatchedBillingCheckpointAdjuster(double percent) implements BatchedBillingCheckpointAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(BatchedBillingCheckpoint item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
