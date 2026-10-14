package com.acme.finance.spendctl.purchasecard.adjustment;

public record ScheduledPurchaseCardBundleRevisionOffsetAdjuster(
        double weight) implements ScheduledPurchaseCardBundleFactor {
    @Override
    public String describe() {
        return String.format("plus revision times %s", weight);
    }

    @Override
    public double adjust(ScheduledPurchaseCardBundle item, double value) {
        return value + (double) item.getRevision() * weight;
    }
}
