package com.acme.finance.investor.commitment.baseline;

public record PercentCommitmentPreferenceAdjuster(double percent) implements CommitmentPreferenceAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(CommitmentPreference item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
