package com.acme.finance.revrec.billing.billingdigest;

public record ManualBillingPolicyBatchSizeOffsetAdjuster(double weight) implements ManualBillingPolicyFactor {
    @Override
    public String describe() {
        return String.format("plus batch size times %s", weight);
    }

    @Override
    public double adjust(ManualBillingPolicy item, double value) {
        return value + (double) item.getBatchSize() * weight;
    }
}
