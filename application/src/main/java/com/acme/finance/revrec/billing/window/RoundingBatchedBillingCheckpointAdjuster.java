package com.acme.finance.revrec.billing.window;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingBatchedBillingCheckpointAdjuster(double step) implements BatchedBillingCheckpointAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(BatchedBillingCheckpoint item, double value) {
        return Numbers.roundTo(value, step);
    }
}
