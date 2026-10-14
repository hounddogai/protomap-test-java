package com.acme.finance.closeops.periodclose.recorditem;

public record MinimumPeriodCloseMetricAdjuster(double minimum) implements PeriodCloseMetricStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(PeriodCloseMetric item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
