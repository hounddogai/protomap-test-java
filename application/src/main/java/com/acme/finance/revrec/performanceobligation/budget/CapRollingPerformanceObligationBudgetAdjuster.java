package com.acme.finance.revrec.performanceobligation.budget;

public record CapRollingPerformanceObligationBudgetAdjuster(
        double cap) implements RollingPerformanceObligationBudgetModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(RollingPerformanceObligationBudget item, double value) {
        return Math.min(value, cap);
    }
}
