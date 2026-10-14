package com.acme.finance.investor.commitment.mapping;

public record CapCommitmentEntryAdjuster(double cap) implements CommitmentEntryStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(CommitmentEntry item, double value) {
        return Math.min(value, cap);
    }
}
