package com.acme.finance.spendctl.purchasecard.adjustment;

public record PurchaseCardAdjustmentBatchSizeOffsetAdjuster(double weight) implements PurchaseCardAdjustmentModifier {
    @Override
    public String describe() {
        return String.format("plus batch size times %s", weight);
    }

    @Override
    public double adjust(PurchaseCardAdjustment item, double value) {
        return value + (double) item.getBatchSize() * weight;
    }
}
