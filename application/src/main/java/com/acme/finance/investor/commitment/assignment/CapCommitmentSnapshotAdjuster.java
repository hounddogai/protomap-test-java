package com.acme.finance.investor.commitment.assignment;

public record CapCommitmentSnapshotAdjuster(double cap) implements CommitmentSnapshotFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(CommitmentSnapshot item, double value) {
        return Math.min(value, cap);
    }
}
