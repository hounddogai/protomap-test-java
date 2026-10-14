package com.acme.finance.revrec.billing.quota;

public record CapBillingQuotaAdjuster(double cap) implements BillingQuotaAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(BillingQuota item, double value) {
        return Math.min(value, cap);
    }
}
