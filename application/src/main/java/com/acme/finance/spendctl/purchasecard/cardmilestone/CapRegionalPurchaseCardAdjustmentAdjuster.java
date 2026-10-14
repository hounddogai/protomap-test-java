package com.acme.finance.spendctl.purchasecard.cardmilestone;

public record CapRegionalPurchaseCardAdjustmentAdjuster(double cap) implements RegionalPurchaseCardAdjustmentStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(RegionalPurchaseCardAdjustment item, double value) {
        return Math.min(value, cap);
    }
}
