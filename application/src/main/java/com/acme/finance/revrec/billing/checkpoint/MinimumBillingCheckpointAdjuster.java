package com.acme.finance.revrec.billing.checkpoint;

public record MinimumBillingCheckpointAdjuster(double minimum) implements BillingCheckpointStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(BillingCheckpoint item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
