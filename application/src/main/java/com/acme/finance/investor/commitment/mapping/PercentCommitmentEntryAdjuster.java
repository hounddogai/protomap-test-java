package com.acme.finance.investor.commitment.mapping;

public record PercentCommitmentEntryAdjuster(double percent) implements CommitmentEntryStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(CommitmentEntry item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
