package com.acme.finance.investor.commitment.forecast;

public record PercentCommitmentAdjustmentAdjuster(double percent) implements CommitmentAdjustmentFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(CommitmentAdjustment item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
