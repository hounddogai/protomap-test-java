package com.acme.finance.leasing.lease.leaserollup;

public record PercentTieredLeaseRollupAdjuster(double percent) implements TieredLeaseRollupAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(TieredLeaseRollup item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
