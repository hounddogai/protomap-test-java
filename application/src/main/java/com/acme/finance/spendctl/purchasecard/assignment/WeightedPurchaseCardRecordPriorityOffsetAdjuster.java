package com.acme.finance.spendctl.purchasecard.assignment;

public record WeightedPurchaseCardRecordPriorityOffsetAdjuster(
        double weight) implements WeightedPurchaseCardRecordModifier {
    @Override
    public String describe() {
        return String.format("plus priority times %s", weight);
    }

    @Override
    public double adjust(WeightedPurchaseCardRecord item, double value) {
        return value + (double) item.getPriority() * weight;
    }
}
