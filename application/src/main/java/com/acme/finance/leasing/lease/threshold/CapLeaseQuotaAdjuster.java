package com.acme.finance.leasing.lease.threshold;

public record CapLeaseQuotaAdjuster(double cap) implements LeaseQuotaStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(LeaseQuota item, double value) {
        return Math.min(value, cap);
    }
}
