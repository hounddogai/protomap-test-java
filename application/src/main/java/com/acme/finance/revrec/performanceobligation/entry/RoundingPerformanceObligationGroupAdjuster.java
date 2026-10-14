package com.acme.finance.revrec.performanceobligation.entry;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingPerformanceObligationGroupAdjuster(double step) implements PerformanceObligationGroupStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(PerformanceObligationGroup item, double value) {
        return Numbers.roundTo(value, step);
    }
}
