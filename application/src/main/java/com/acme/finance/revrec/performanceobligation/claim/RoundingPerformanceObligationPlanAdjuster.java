package com.acme.finance.revrec.performanceobligation.claim;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingPerformanceObligationPlanAdjuster(double step) implements PerformanceObligationPlanFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(PerformanceObligationPlan item, double value) {
        return Numbers.roundTo(value, step);
    }
}
