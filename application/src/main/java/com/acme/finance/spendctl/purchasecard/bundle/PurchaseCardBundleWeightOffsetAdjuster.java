package com.acme.finance.spendctl.purchasecard.bundle;

public record PurchaseCardBundleWeightOffsetAdjuster(double weight) implements PurchaseCardBundleModifier {
    @Override
    public String describe() {
        return String.format("plus weight times %s", weight);
    }

    @Override
    public double adjust(PurchaseCardBundle item, double value) {
        return value + item.getWeight() * weight;
    }
}
