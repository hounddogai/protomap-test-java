package com.acme.finance.investor.commitment.commitmentsnapshot;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingScheduledCommitmentSnapshotAdjuster(double step) implements ScheduledCommitmentSnapshotStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(ScheduledCommitmentSnapshot item, double value) {
        return Numbers.roundTo(value, step);
    }
}
