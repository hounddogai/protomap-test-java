package com.acme.finance.revrec.performanceobligation.obligationcycle;

public record PercentFallbackPerformanceObligationCycleAdjuster(
        double percent) implements FallbackPerformanceObligationCycleFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(FallbackPerformanceObligationCycle item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
