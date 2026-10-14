package com.acme.finance.investor.commitment.assignment;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingCommitmentSnapshotAdjuster(double step) implements CommitmentSnapshotFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(CommitmentSnapshot item, double value) {
        return Numbers.roundTo(value, step);
    }
}
