package com.acme.finance.leasing.lease.recorditem;

public record PercentManualLeaseQuotaAdjuster(double percent) implements ManualLeaseQuotaFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(ManualLeaseQuota item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
