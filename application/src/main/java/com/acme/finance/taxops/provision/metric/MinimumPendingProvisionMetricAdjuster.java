package com.acme.finance.taxops.provision.metric;

public record MinimumPendingProvisionMetricAdjuster(double minimum) implements PendingProvisionMetricStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(PendingProvisionMetric item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
