package com.acme.finance.investor.commitment.proposal;

public record MinimumPendingCommitmentWindowAdjuster(double minimum) implements PendingCommitmentWindowStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(PendingCommitmentWindow item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
