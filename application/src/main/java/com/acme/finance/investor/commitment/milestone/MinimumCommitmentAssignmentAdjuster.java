package com.acme.finance.investor.commitment.milestone;

public record MinimumCommitmentAssignmentAdjuster(double minimum) implements CommitmentAssignmentStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(CommitmentAssignment item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
