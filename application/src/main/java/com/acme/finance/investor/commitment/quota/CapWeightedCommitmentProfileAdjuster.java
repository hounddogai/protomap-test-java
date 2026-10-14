package com.acme.finance.investor.commitment.quota;

public record CapWeightedCommitmentProfileAdjuster(double cap) implements WeightedCommitmentProfileFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(WeightedCommitmentProfile item, double value) {
        return Math.min(value, cap);
    }
}
