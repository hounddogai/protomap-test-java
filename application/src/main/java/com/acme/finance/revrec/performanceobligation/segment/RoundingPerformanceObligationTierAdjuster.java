package com.acme.finance.revrec.performanceobligation.segment;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingPerformanceObligationTierAdjuster(double step) implements PerformanceObligationTierAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(PerformanceObligationTier item, double value) {
        return Numbers.roundTo(value, step);
    }
}
