package com.acme.finance.taxops.provision.allocation;

public record PercentProvisionCheckpointAdjuster(double percent) implements ProvisionCheckpointModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(ProvisionCheckpoint item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
