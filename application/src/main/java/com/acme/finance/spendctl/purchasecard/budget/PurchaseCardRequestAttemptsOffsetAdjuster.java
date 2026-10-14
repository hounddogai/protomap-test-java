package com.acme.finance.spendctl.purchasecard.budget;

public record PurchaseCardRequestAttemptsOffsetAdjuster(double weight) implements PurchaseCardRequestAdjuster {
    @Override
    public String describe() {
        return String.format("plus attempts times %s", weight);
    }

    @Override
    public double adjust(PurchaseCardRequest item, double value) {
        return value + (double) item.getAttempts() * weight;
    }
}
