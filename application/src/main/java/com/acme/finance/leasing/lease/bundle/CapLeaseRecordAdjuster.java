package com.acme.finance.leasing.lease.bundle;

public record CapLeaseRecordAdjuster(double cap) implements LeaseRecordStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(LeaseRecord item, double value) {
        return Math.min(value, cap);
    }
}
