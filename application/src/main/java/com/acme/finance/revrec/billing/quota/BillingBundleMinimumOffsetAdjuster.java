package com.acme.finance.revrec.billing.quota;

public record BillingBundleMinimumOffsetAdjuster(double weight) implements BillingBundleModifier {
    @Override
    public String describe() {
        return String.format("plus minimum times %s", weight);
    }

    @Override
    public double adjust(BillingBundle item, double value) {
        return value + item.getMinimum() * weight;
    }
}
