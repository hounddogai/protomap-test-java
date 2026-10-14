package com.acme.finance.credit.covenant.metric;

public record MinimumCovenantMetricAdjuster(double minimum) implements CovenantMetricStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(CovenantMetric item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
