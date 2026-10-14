package com.acme.finance.spendctl.purchasecard.review;

public record PercentPurchaseCardAllocationAdjuster(double percent) implements PurchaseCardAllocationModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(PurchaseCardAllocation item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
