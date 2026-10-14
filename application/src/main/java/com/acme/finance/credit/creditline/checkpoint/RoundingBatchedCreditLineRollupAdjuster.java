package com.acme.finance.credit.creditline.checkpoint;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingBatchedCreditLineRollupAdjuster(double step) implements BatchedCreditLineRollupStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(BatchedCreditLineRollup item, double value) {
        return Numbers.roundTo(value, step);
    }
}
