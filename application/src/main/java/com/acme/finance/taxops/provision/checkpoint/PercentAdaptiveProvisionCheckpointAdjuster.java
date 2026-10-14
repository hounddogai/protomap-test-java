package com.acme.finance.taxops.provision.checkpoint;

public record PercentAdaptiveProvisionCheckpointAdjuster(
        double percent) implements AdaptiveProvisionCheckpointAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(AdaptiveProvisionCheckpoint item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
