package com.acme.finance.investor.commitment.baseline;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingCommitmentBaselineAdjuster(double step) implements CommitmentBaselineFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(CommitmentBaseline item, double value) {
        return Numbers.roundTo(value, step);
    }
}
