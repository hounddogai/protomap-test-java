package com.acme.finance.investor.commitment.proposal;

public record CapPendingCommitmentWindowAdjuster(double cap) implements PendingCommitmentWindowStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(PendingCommitmentWindow item, double value) {
        return Math.min(value, cap);
    }
}
