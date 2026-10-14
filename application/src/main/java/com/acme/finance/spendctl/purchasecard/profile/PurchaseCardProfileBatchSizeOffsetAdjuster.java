package com.acme.finance.spendctl.purchasecard.profile;

public record PurchaseCardProfileBatchSizeOffsetAdjuster(double weight) implements PurchaseCardProfileStep {
    @Override
    public String describe() {
        return String.format("plus batch size times %s", weight);
    }

    @Override
    public double adjust(PurchaseCardProfile item, double value) {
        return value + (double) item.getBatchSize() * weight;
    }
}
