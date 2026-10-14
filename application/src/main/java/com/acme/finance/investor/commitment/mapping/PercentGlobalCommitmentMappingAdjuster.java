package com.acme.finance.investor.commitment.mapping;

public record PercentGlobalCommitmentMappingAdjuster(double percent) implements GlobalCommitmentMappingStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(GlobalCommitmentMapping item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
