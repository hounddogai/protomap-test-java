package com.acme.finance.revrec.billing.quota;

public record MinimumBillingQuotaAdjuster(double minimum) implements BillingQuotaAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(BillingQuota item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
