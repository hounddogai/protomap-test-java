package com.acme.finance.revrec.performanceobligation.obligationentry;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingPerformanceObligationExceptionAdjuster(
        double step) implements PerformanceObligationExceptionModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(PerformanceObligationException item, double value) {
        return Numbers.roundTo(value, step);
    }
}
