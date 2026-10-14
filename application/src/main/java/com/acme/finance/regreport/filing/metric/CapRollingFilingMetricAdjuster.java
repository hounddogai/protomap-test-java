package com.acme.finance.regreport.filing.metric;

public record CapRollingFilingMetricAdjuster(double cap) implements RollingFilingMetricAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(RollingFilingMetric item, double value) {
        return Math.min(value, cap);
    }
}
