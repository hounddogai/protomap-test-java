package com.acme.finance.revrec.billing.billingdigest;

public record CapBillingAuditAdjuster(double cap) implements BillingAuditFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(BillingAudit item, double value) {
        return Math.min(value, cap);
    }
}
