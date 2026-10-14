package com.acme.finance.taxops.provision.metric;

public record PercentPendingProvisionMetricAdjuster(double percent) implements PendingProvisionMetricStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(PendingProvisionMetric item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
