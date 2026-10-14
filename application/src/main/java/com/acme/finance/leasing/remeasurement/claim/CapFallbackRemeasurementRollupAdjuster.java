package com.acme.finance.leasing.remeasurement.claim;

public record CapFallbackRemeasurementRollupAdjuster(double cap) implements FallbackRemeasurementRollupFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(FallbackRemeasurementRollup item, double value) {
        return Math.min(value, cap);
    }
}
