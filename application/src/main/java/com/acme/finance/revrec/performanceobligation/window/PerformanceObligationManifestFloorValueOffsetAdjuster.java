package com.acme.finance.revrec.performanceobligation.window;

public record PerformanceObligationManifestFloorValueOffsetAdjuster(
        double weight) implements PerformanceObligationManifestStep {
    @Override
    public String describe() {
        return String.format("plus floor value times %s", weight);
    }

    @Override
    public double adjust(PerformanceObligationManifest item, double value) {
        return value + item.getFloorValue() * weight;
    }
}
