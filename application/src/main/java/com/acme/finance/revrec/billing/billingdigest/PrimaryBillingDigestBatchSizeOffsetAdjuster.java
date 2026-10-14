package com.acme.finance.revrec.billing.billingdigest;

public record PrimaryBillingDigestBatchSizeOffsetAdjuster(double weight) implements PrimaryBillingDigestStep {
    @Override
    public String describe() {
        return String.format("plus batch size times %s", weight);
    }

    @Override
    public double adjust(PrimaryBillingDigest item, double value) {
        return value + (double) item.getBatchSize() * weight;
    }
}
