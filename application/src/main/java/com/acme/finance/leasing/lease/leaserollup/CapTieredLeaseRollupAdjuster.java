package com.acme.finance.leasing.lease.leaserollup;

public record CapTieredLeaseRollupAdjuster(double cap) implements TieredLeaseRollupAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(TieredLeaseRollup item, double value) {
        return Math.min(value, cap);
    }
}
