package com.acme.finance.investor.commitment.commitmenttarget;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingBatchedCommitmentTargetAdjuster(double step) implements BatchedCommitmentTargetAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(BatchedCommitmentTarget item, double value) {
        return Numbers.roundTo(value, step);
    }
}
