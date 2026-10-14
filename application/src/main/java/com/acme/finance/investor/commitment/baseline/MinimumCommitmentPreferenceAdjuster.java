package com.acme.finance.investor.commitment.baseline;

public record MinimumCommitmentPreferenceAdjuster(double minimum) implements CommitmentPreferenceAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(CommitmentPreference item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
