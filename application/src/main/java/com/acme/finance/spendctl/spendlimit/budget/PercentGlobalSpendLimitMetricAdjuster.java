package com.acme.finance.spendctl.spendlimit.budget;

public record PercentGlobalSpendLimitMetricAdjuster(double percent) implements GlobalSpendLimitMetricFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(GlobalSpendLimitMetric item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
