package com.acme.finance.spendctl.purchasecard.preference;

public record CapPurchaseCardEntryAdjuster(double cap) implements PurchaseCardEntryAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(PurchaseCardEntry item, double value) {
        return Math.min(value, cap);
    }
}
