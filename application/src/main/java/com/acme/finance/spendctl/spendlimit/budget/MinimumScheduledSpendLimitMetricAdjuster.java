package com.acme.finance.spendctl.spendlimit.budget;

public record MinimumScheduledSpendLimitMetricAdjuster(double minimum) implements ScheduledSpendLimitMetricFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(ScheduledSpendLimitMetric item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
