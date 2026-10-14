package com.acme.finance.investor.commitment.milestone;

public record PercentCommitmentMappingAdjuster(double percent) implements CommitmentMappingModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(CommitmentMapping item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
