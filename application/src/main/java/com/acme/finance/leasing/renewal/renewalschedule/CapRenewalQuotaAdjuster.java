package com.acme.finance.leasing.renewal.renewalschedule;

public record CapRenewalQuotaAdjuster(double cap) implements RenewalQuotaAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(RenewalQuota item, double value) {
        return Math.min(value, cap);
    }
}
