package com.acme.finance.leasing.lease.slot;

public record PercentManualLeaseRollupAdjuster(double percent) implements ManualLeaseRollupFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(ManualLeaseRollup item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
