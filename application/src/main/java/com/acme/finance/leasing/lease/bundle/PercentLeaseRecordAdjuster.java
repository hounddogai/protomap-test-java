package com.acme.finance.leasing.lease.bundle;

public record PercentLeaseRecordAdjuster(double percent) implements LeaseRecordStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(LeaseRecord item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
