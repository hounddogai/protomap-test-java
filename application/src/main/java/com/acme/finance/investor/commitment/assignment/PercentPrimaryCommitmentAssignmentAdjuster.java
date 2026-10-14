package com.acme.finance.investor.commitment.assignment;

public record PercentPrimaryCommitmentAssignmentAdjuster(
        double percent) implements PrimaryCommitmentAssignmentAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(PrimaryCommitmentAssignment item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
