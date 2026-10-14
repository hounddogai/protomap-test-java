package com.acme.finance.spendctl.purchasecard.cardmilestone;

public record MinimumAdaptivePurchaseCardBundleAdjuster(double minimum) implements AdaptivePurchaseCardBundleFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(AdaptivePurchaseCardBundle item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
