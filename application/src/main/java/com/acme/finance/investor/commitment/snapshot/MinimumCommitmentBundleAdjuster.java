package com.acme.finance.investor.commitment.snapshot;

public record MinimumCommitmentBundleAdjuster(double minimum) implements CommitmentBundleFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(CommitmentBundle item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
