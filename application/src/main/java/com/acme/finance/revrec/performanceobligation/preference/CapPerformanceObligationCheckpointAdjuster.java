package com.acme.finance.revrec.performanceobligation.preference;

public record CapPerformanceObligationCheckpointAdjuster(
        double cap) implements PerformanceObligationCheckpointAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(PerformanceObligationCheckpoint item, double value) {
        return Math.min(value, cap);
    }
}
