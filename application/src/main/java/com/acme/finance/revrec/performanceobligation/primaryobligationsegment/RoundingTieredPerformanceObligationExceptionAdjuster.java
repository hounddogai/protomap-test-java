package com.acme.finance.revrec.performanceobligation.primaryobligationsegment;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingTieredPerformanceObligationExceptionAdjuster(
        double step) implements TieredPerformanceObligationExceptionModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(TieredPerformanceObligationException item, double value) {
        return Numbers.roundTo(value, step);
    }
}
