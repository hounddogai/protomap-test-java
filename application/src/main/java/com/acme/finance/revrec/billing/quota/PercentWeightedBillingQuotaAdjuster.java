package com.acme.finance.revrec.billing.quota;

public record PercentWeightedBillingQuotaAdjuster(double percent) implements WeightedBillingQuotaFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(WeightedBillingQuota item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
