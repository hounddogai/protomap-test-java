package com.acme.finance.spendctl.purchasecard.cardmilestone;

public record CapAdaptivePurchaseCardBundleAdjuster(double cap) implements AdaptivePurchaseCardBundleFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(AdaptivePurchaseCardBundle item, double value) {
        return Math.min(value, cap);
    }
}
