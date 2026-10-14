package com.acme.finance.leasing.lease.slot;

public record PercentManualLeaseBaselineAdjuster(double percent) implements ManualLeaseBaselineAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(ManualLeaseBaseline item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
