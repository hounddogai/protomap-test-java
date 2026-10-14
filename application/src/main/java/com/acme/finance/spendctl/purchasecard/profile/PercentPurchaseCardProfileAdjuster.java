package com.acme.finance.spendctl.purchasecard.profile;

public record PercentPurchaseCardProfileAdjuster(double percent) implements PurchaseCardProfileStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(PurchaseCardProfile item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
