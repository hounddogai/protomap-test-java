package com.acme.finance.revrec.billing.quota;

public record PercentBillingBundleAdjuster(double percent) implements BillingBundleModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(BillingBundle item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
