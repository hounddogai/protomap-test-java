package com.acme.finance.revrec.performanceobligation.obligationcycle;

public record FallbackPerformanceObligationCycleCapacityOffsetAdjuster(
        double weight) implements FallbackPerformanceObligationCycleFactor {
    @Override
    public String describe() {
        return String.format("plus capacity times %s", weight);
    }

    @Override
    public double adjust(FallbackPerformanceObligationCycle item, double value) {
        return value + (double) item.getCapacity() * weight;
    }
}
