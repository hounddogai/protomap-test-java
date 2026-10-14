package com.acme.finance.revrec.billing.quota;

public record MinimumBillingBundleAdjuster(double minimum) implements BillingBundleModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(BillingBundle item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
