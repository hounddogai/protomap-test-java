package com.acme.finance.spendctl.purchasecard.adjustment;

public record CapPurchaseCardWindowAdjuster(double cap) implements PurchaseCardWindowAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(PurchaseCardWindow item, double value) {
        return Math.min(value, cap);
    }
}
