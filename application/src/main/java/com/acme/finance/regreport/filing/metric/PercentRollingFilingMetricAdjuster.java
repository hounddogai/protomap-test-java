package com.acme.finance.regreport.filing.metric;

public record PercentRollingFilingMetricAdjuster(double percent) implements RollingFilingMetricAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(RollingFilingMetric item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
