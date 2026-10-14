package com.acme.finance.spendctl.purchasecard.policy;

public record CapTieredPurchaseCardExceptionAdjuster(double cap) implements TieredPurchaseCardExceptionAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(TieredPurchaseCardException item, double value) {
        return Math.min(value, cap);
    }
}
