package com.acme.finance.credit.covenant.metric;

public record PercentCovenantMetricAdjuster(double percent) implements CovenantMetricStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(CovenantMetric item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
