package com.acme.finance.spendctl.purchasecard.bundle;

public record PercentPurchaseCardBundleAdjuster(double percent) implements PurchaseCardBundleModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(PurchaseCardBundle item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
