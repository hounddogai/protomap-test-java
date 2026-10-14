package com.acme.finance.revrec.billing.window;

public record BatchedBillingCheckpointAttemptsOffsetAdjuster(
        double weight) implements BatchedBillingCheckpointAdjuster {
    @Override
    public String describe() {
        return String.format("plus attempts times %s", weight);
    }

    @Override
    public double adjust(BatchedBillingCheckpoint item, double value) {
        return value + (double) item.getAttempts() * weight;
    }
}
