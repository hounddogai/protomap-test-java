package com.acme.finance.spendctl.purchasecard.cardmilestone;

public record PercentRegionalPurchaseCardAdjustmentAdjuster(
        double percent) implements RegionalPurchaseCardAdjustmentStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(RegionalPurchaseCardAdjustment item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
