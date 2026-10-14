package com.acme.finance.investor.commitment.forecast;

public record MinimumCommitmentSummaryAdjuster(double minimum) implements CommitmentSummaryAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(CommitmentSummary item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
