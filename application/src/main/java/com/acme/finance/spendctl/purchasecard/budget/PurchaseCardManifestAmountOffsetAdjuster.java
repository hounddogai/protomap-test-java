package com.acme.finance.spendctl.purchasecard.budget;

public record PurchaseCardManifestAmountOffsetAdjuster(double weight) implements PurchaseCardManifestStep {
    @Override
    public String describe() {
        return String.format("plus amount times %s", weight);
    }

    @Override
    public double adjust(PurchaseCardManifest item, double value) {
        return value + item.getAmount() * weight;
    }
}
