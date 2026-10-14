package com.acme.finance.leasing.lease.preference;

public record CapLeaseSnapshotAdjuster(double cap) implements LeaseSnapshotFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(LeaseSnapshot item, double value) {
        return Math.min(value, cap);
    }
}
