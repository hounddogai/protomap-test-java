package com.acme.finance.investor.distribution.profile;

public record CapAdaptiveDistributionCheckpointAdjuster(double cap) implements AdaptiveDistributionCheckpointStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(AdaptiveDistributionCheckpoint item, double value) {
        return Math.min(value, cap);
    }
}
