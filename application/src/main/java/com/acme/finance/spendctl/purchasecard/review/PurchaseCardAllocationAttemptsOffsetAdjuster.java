package com.acme.finance.spendctl.purchasecard.review;

public record PurchaseCardAllocationAttemptsOffsetAdjuster(double weight) implements PurchaseCardAllocationModifier {
    @Override
    public String describe() {
        return String.format("plus attempts times %s", weight);
    }

    @Override
    public double adjust(PurchaseCardAllocation item, double value) {
        return value + (double) item.getAttempts() * weight;
    }
}
