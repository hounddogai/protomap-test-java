package com.acme.finance.leasing.lease.recorditem;

public record PercentPendingLeaseRecordAdjuster(double percent) implements PendingLeaseRecordStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(PendingLeaseRecord item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
