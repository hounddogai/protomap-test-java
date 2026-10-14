package com.acme.finance.revrec.performanceobligation.adjustment;

public record MinimumPerformanceObligationAuditAdjuster(double minimum) implements PerformanceObligationAuditStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(PerformanceObligationAudit item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
