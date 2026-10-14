package com.acme.finance.investor.commitment.milestone;

public record CapCommitmentAssignmentAdjuster(double cap) implements CommitmentAssignmentStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(CommitmentAssignment item, double value) {
        return Math.min(value, cap);
    }
}
