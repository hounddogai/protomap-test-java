package com.acme.finance.revrec.performanceobligation.segment;

public record PercentPerformanceObligationBudgetAdjuster(double percent) implements PerformanceObligationBudgetStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(PerformanceObligationBudget item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
