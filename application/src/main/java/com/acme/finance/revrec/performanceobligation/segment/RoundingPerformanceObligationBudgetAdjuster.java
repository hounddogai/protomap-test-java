package com.acme.finance.revrec.performanceobligation.segment;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingPerformanceObligationBudgetAdjuster(double step) implements PerformanceObligationBudgetStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(PerformanceObligationBudget item, double value) {
        return Numbers.roundTo(value, step);
    }
}
