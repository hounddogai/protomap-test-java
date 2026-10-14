package com.acme.finance.revrec.billing.checkpoint;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingBillingCheckpointAdjuster(double step) implements BillingCheckpointStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(BillingCheckpoint item, double value) {
        return Numbers.roundTo(value, step);
    }
}
