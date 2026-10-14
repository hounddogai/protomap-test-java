package com.acme.finance.revrec.performanceobligation.segment;

public record CapPerformanceObligationBudgetAdjuster(double cap) implements PerformanceObligationBudgetStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(PerformanceObligationBudget item, double value) {
        return Math.min(value, cap);
    }
}
