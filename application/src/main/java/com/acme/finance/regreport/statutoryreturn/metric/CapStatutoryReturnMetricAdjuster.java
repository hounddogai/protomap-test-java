package com.acme.finance.regreport.statutoryreturn.metric;

public record CapStatutoryReturnMetricAdjuster(double cap) implements StatutoryReturnMetricFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(StatutoryReturnMetric item, double value) {
        return Math.min(value, cap);
    }
}
