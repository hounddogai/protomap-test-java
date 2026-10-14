package com.acme.finance.taxops.provision.allocation;

public record ProvisionCheckpointExposureOffsetAdjuster(double weight) implements ProvisionCheckpointModifier {
    @Override
    public String describe() {
        return String.format("plus exposure times %s", weight);
    }

    @Override
    public double adjust(ProvisionCheckpoint item, double value) {
        return value + item.getExposure() * weight;
    }
}
