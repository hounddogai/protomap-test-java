package com.acme.finance.investor.commitment.snapshot;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingCommitmentBundleAdjuster(double step) implements CommitmentBundleFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(CommitmentBundle item, double value) {
        return Numbers.roundTo(value, step);
    }
}
