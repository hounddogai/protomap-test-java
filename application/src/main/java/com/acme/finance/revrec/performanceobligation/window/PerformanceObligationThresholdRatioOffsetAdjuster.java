package com.acme.finance.revrec.performanceobligation.window;

public record PerformanceObligationThresholdRatioOffsetAdjuster(
        double weight) implements PerformanceObligationThresholdStep {
    @Override
    public String describe() {
        return String.format("plus ratio times %s", weight);
    }

    @Override
    public double adjust(PerformanceObligationThreshold item, double value) {
        return value + item.getRatio() * weight;
    }
}
