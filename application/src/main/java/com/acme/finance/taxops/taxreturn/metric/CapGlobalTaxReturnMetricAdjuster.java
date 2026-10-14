package com.acme.finance.taxops.taxreturn.metric;

public record CapGlobalTaxReturnMetricAdjuster(double cap) implements GlobalTaxReturnMetricAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(GlobalTaxReturnMetric item, double value) {
        return Math.min(value, cap);
    }
}
