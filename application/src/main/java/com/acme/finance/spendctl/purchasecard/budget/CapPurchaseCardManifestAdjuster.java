package com.acme.finance.spendctl.purchasecard.budget;

public record CapPurchaseCardManifestAdjuster(double cap) implements PurchaseCardManifestStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(PurchaseCardManifest item, double value) {
        return Math.min(value, cap);
    }
}
