package com.acme.finance.closeops.accrual.quota;

public record AccrualQuotaRetriesOffsetAdjuster(double weight) implements AccrualQuotaModifier {
    @Override
    public String describe() {
        return String.format("plus retries times %s", weight);
    }

    @Override
    public double adjust(AccrualQuota item, double value) {
        return value + (double) item.getRetries() * weight;
    }
}
