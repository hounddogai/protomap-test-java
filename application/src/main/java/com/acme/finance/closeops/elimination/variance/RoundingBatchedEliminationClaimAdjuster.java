package com.acme.finance.closeops.elimination.variance;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingBatchedEliminationClaimAdjuster(double step) implements BatchedEliminationClaimAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(BatchedEliminationClaim item, double value) {
        return Numbers.roundTo(value, step);
    }
}
