package com.acme.finance.leasing.lease.notice;

public record PercentLeaseOverrideAdjuster(double percent) implements LeaseOverrideStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(LeaseOverride item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
