package com.acme.finance.investor.commitment.snapshot;

public record PercentGlobalCommitmentSnapshotAdjuster(double percent) implements GlobalCommitmentSnapshotFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(GlobalCommitmentSnapshot item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
