package com.acme.finance.spendctl.purchasecard.claim;

public record CapManualPurchaseCardTemplateAdjuster(double cap) implements ManualPurchaseCardTemplateModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(ManualPurchaseCardTemplate item, double value) {
        return Math.min(value, cap);
    }
}
