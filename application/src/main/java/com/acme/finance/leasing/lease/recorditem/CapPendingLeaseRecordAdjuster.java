package com.acme.finance.leasing.lease.recorditem;

public record CapPendingLeaseRecordAdjuster(double cap) implements PendingLeaseRecordStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(PendingLeaseRecord item, double value) {
        return Math.min(value, cap);
    }
}
