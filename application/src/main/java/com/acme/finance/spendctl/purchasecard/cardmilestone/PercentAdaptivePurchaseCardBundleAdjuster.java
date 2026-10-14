package com.acme.finance.spendctl.purchasecard.cardmilestone;

public record PercentAdaptivePurchaseCardBundleAdjuster(double percent) implements AdaptivePurchaseCardBundleFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(AdaptivePurchaseCardBundle item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
