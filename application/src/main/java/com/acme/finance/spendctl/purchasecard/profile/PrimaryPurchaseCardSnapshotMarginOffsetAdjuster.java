package com.acme.finance.spendctl.purchasecard.profile;

public record PrimaryPurchaseCardSnapshotMarginOffsetAdjuster(
        double weight) implements PrimaryPurchaseCardSnapshotFactor {
    @Override
    public String describe() {
        return String.format("plus margin times %s", weight);
    }

    @Override
    public double adjust(PrimaryPurchaseCardSnapshot item, double value) {
        return value + item.getMargin() * weight;
    }
}
