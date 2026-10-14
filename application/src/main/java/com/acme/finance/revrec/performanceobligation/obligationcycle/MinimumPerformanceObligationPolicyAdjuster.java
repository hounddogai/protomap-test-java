package com.acme.finance.revrec.performanceobligation.obligationcycle;

public record MinimumPerformanceObligationPolicyAdjuster(double minimum) implements PerformanceObligationPolicyStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(PerformanceObligationPolicy item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
