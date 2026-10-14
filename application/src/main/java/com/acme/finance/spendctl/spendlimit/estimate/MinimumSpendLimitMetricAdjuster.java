package com.acme.finance.spendctl.spendlimit.estimate;

public record MinimumSpendLimitMetricAdjuster(double minimum) implements SpendLimitMetricStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(SpendLimitMetric item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
