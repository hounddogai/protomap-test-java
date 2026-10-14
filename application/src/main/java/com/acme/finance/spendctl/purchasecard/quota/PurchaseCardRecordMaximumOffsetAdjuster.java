package com.acme.finance.spendctl.purchasecard.quota;

public record PurchaseCardRecordMaximumOffsetAdjuster(double weight) implements PurchaseCardRecordStep {
    @Override
    public String describe() {
        return String.format("plus maximum times %s", weight);
    }

    @Override
    public double adjust(PurchaseCardRecord item, double value) {
        return value + item.getMaximum() * weight;
    }
}
