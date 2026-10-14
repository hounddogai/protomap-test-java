package com.acme.finance.spendctl.purchasecard.assignment;

public record CapPurchaseCardPolicyAdjuster(double cap) implements PurchaseCardPolicyFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(PurchaseCardPolicy item, double value) {
        return Math.min(value, cap);
    }
}
