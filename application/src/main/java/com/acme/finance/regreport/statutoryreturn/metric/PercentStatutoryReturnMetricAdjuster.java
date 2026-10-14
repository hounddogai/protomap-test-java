package com.acme.finance.regreport.statutoryreturn.metric;

public record PercentStatutoryReturnMetricAdjuster(double percent) implements StatutoryReturnMetricFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(StatutoryReturnMetric item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
