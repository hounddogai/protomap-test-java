package com.acme.finance.revrec.billing.billingdigest;

public record BillingAuditExpiresAtOffsetAdjuster(double weight) implements BillingAuditFactor {
    @Override
    public String describe() {
        return String.format("plus expires at times %s", weight);
    }

    @Override
    public double adjust(BillingAudit item, double value) {
        return value + (double) item.getExpiresAt() * weight;
    }
}
