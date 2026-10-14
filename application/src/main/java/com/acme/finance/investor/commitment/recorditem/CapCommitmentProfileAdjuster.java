package com.acme.finance.investor.commitment.recorditem;

public record CapCommitmentProfileAdjuster(double cap) implements CommitmentProfileFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(CommitmentProfile item, double value) {
        return Math.min(value, cap);
    }
}
