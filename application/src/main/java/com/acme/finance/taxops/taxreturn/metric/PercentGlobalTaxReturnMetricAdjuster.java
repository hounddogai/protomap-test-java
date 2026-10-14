package com.acme.finance.taxops.taxreturn.metric;

public record PercentGlobalTaxReturnMetricAdjuster(double percent) implements GlobalTaxReturnMetricAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(GlobalTaxReturnMetric item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
