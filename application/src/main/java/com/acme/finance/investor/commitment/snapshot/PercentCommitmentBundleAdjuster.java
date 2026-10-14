package com.acme.finance.investor.commitment.snapshot;

public record PercentCommitmentBundleAdjuster(double percent) implements CommitmentBundleFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(CommitmentBundle item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
