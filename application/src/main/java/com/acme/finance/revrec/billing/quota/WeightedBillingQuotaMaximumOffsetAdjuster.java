package com.acme.finance.revrec.billing.quota;

public record WeightedBillingQuotaMaximumOffsetAdjuster(double weight) implements WeightedBillingQuotaFactor {
    @Override
    public String describe() {
        return String.format("plus maximum times %s", weight);
    }

    @Override
    public double adjust(WeightedBillingQuota item, double value) {
        return value + item.getMaximum() * weight;
    }
}
