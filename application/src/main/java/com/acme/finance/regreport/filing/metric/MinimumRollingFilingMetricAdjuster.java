package com.acme.finance.regreport.filing.metric;

public record MinimumRollingFilingMetricAdjuster(double minimum) implements RollingFilingMetricAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(RollingFilingMetric item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
