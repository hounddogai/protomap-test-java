package com.acme.finance.revrec.billing.quota;

public record BillingQuotaCreatedAtOffsetAdjuster(double weight) implements BillingQuotaAdjuster {
    @Override
    public String describe() {
        return String.format("plus created at times %s", weight);
    }

    @Override
    public double adjust(BillingQuota item, double value) {
        return value + (double) item.getCreatedAt() * weight;
    }
}
