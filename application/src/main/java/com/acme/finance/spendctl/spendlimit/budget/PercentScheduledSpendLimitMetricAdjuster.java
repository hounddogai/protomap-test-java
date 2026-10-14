package com.acme.finance.spendctl.spendlimit.budget;

public record PercentScheduledSpendLimitMetricAdjuster(double percent) implements ScheduledSpendLimitMetricFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(ScheduledSpendLimitMetric item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
