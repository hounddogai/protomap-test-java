package com.acme.finance.revrec.performanceobligation.obligationcycle;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingPerformanceObligationPolicyAdjuster(double step) implements PerformanceObligationPolicyStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(PerformanceObligationPolicy item, double value) {
        return Numbers.roundTo(value, step);
    }
}
