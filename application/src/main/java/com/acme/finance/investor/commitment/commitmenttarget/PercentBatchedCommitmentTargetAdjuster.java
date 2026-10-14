package com.acme.finance.investor.commitment.commitmenttarget;

public record PercentBatchedCommitmentTargetAdjuster(double percent) implements BatchedCommitmentTargetAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(BatchedCommitmentTarget item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
