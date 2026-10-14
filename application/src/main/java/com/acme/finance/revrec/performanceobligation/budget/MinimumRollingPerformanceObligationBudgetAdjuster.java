package com.acme.finance.revrec.performanceobligation.budget;

public record MinimumRollingPerformanceObligationBudgetAdjuster(
        double minimum) implements RollingPerformanceObligationBudgetModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(RollingPerformanceObligationBudget item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
