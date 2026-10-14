package com.acme.finance.investor.commitment.audit;

public record PercentWeightedCommitmentBaselineAdjuster(double percent) implements WeightedCommitmentBaselineStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(WeightedCommitmentBaseline item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
