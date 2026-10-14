package com.acme.finance.revrec.performanceobligation.obligationcycle;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingFallbackPerformanceObligationCycleAdjuster(
        double step) implements FallbackPerformanceObligationCycleFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(FallbackPerformanceObligationCycle item, double value) {
        return Numbers.roundTo(value, step);
    }
}
