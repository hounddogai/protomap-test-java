package com.acme.finance.revrec.performanceobligation.obligationcycle;

public record CapFallbackPerformanceObligationCycleAdjuster(
        double cap) implements FallbackPerformanceObligationCycleFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(FallbackPerformanceObligationCycle item, double value) {
        return Math.min(value, cap);
    }
}
