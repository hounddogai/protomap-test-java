package com.acme.finance.taxops.nexus.threshold;

public record DefaultNexusThresholdExposureOffsetAdjuster(double weight) implements DefaultNexusThresholdStep {
    @Override
    public String describe() {
        return String.format("plus exposure times %s", weight);
    }

    @Override
    public double adjust(DefaultNexusThreshold item, double value) {
        return value + item.getExposure() * weight;
    }
}
