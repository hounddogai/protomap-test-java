package com.acme.finance.revrec.performanceobligation.claim;

public record MinimumPerformanceObligationPlanAdjuster(double minimum) implements PerformanceObligationPlanFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(PerformanceObligationPlan item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
