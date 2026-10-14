package com.acme.finance.leasing.lease.plan;

public record PercentLeaseMetricAdjuster(double percent) implements LeaseMetricStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(LeaseMetric item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
