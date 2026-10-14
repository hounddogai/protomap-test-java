package com.acme.finance.investor.commitment.window;

public record MinimumCommitmentWindowAdjuster(double minimum) implements CommitmentWindowStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(CommitmentWindow item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
