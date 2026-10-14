package com.acme.finance.revrec.billing.quota;

public record CapBillingBundleAdjuster(double cap) implements BillingBundleModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(BillingBundle item, double value) {
        return Math.min(value, cap);
    }
}
