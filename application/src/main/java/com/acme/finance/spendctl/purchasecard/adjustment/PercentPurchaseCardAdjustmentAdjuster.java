package com.acme.finance.spendctl.purchasecard.adjustment;

public record PercentPurchaseCardAdjustmentAdjuster(double percent) implements PurchaseCardAdjustmentModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(PurchaseCardAdjustment item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
