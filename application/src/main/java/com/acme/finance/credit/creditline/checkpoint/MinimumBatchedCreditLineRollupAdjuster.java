package com.acme.finance.credit.creditline.checkpoint;

public record MinimumBatchedCreditLineRollupAdjuster(double minimum) implements BatchedCreditLineRollupStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(BatchedCreditLineRollup item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
