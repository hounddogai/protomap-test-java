package com.acme.finance.revrec.performanceobligation.window;

public record PerformanceObligationWindowCapacityOffsetAdjuster(
        double weight) implements PerformanceObligationWindowStep {
    @Override
    public String describe() {
        return String.format("plus capacity times %s", weight);
    }

    @Override
    public double adjust(PerformanceObligationWindow item, double value) {
        return value + (double) item.getCapacity() * weight;
    }
}
