package com.acme.finance.leasing.lease.slot;

public record CapManualLeaseBaselineAdjuster(double cap) implements ManualLeaseBaselineAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(ManualLeaseBaseline item, double value) {
        return Math.min(value, cap);
    }
}
