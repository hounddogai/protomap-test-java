package com.acme.finance.leasing.lease.recorditem;

public record MinimumManualLeaseQuotaAdjuster(double minimum) implements ManualLeaseQuotaFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(ManualLeaseQuota item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
