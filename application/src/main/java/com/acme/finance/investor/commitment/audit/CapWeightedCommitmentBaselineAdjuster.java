package com.acme.finance.investor.commitment.audit;

public record CapWeightedCommitmentBaselineAdjuster(double cap) implements WeightedCommitmentBaselineStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(WeightedCommitmentBaseline item, double value) {
        return Math.min(value, cap);
    }
}
