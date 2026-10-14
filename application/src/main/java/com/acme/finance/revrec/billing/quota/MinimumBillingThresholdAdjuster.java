package com.acme.finance.revrec.billing.quota;

public record MinimumBillingThresholdAdjuster(double minimum) implements BillingThresholdAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(BillingThreshold item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
