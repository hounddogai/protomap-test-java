package com.acme.finance.spendctl.purchasecard.review;

public record CapPurchaseCardAllocationAdjuster(double cap) implements PurchaseCardAllocationModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(PurchaseCardAllocation item, double value) {
        return Math.min(value, cap);
    }
}
