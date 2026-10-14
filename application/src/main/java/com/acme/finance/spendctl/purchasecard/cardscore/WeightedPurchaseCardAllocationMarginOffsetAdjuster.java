package com.acme.finance.spendctl.purchasecard.cardscore;

public record WeightedPurchaseCardAllocationMarginOffsetAdjuster(
        double weight) implements WeightedPurchaseCardAllocationAdjuster {
    @Override
    public String describe() {
        return String.format("plus margin times %s", weight);
    }

    @Override
    public double adjust(WeightedPurchaseCardAllocation item, double value) {
        return value + item.getMargin() * weight;
    }
}
