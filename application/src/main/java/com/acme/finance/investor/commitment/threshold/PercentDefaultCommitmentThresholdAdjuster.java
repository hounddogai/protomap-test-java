package com.acme.finance.investor.commitment.threshold;

public record PercentDefaultCommitmentThresholdAdjuster(double percent) implements DefaultCommitmentThresholdAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(DefaultCommitmentThreshold item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
