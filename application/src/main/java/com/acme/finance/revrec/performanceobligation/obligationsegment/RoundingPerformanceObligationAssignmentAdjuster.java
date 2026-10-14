package com.acme.finance.revrec.performanceobligation.obligationsegment;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingPerformanceObligationAssignmentAdjuster(
        double step) implements PerformanceObligationAssignmentAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(PerformanceObligationAssignment item, double value) {
        return Numbers.roundTo(value, step);
    }
}
