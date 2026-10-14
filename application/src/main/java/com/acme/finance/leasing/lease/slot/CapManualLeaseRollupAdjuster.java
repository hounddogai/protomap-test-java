package com.acme.finance.leasing.lease.slot;

public record CapManualLeaseRollupAdjuster(double cap) implements ManualLeaseRollupFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(ManualLeaseRollup item, double value) {
        return Math.min(value, cap);
    }
}
