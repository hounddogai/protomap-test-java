package com.acme.finance.investor.commitment.baseline;

public record CapCommitmentBaselineAdjuster(double cap) implements CommitmentBaselineFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(CommitmentBaseline item, double value) {
        return Math.min(value, cap);
    }
}
