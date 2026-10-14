package com.acme.finance.spendctl.purchasecard.score;

public record PurchaseCardScoreEndsAtOffsetAdjuster(double weight) implements PurchaseCardScoreAdjuster {
    @Override
    public String describe() {
        return String.format("plus ends at times %s", weight);
    }

    @Override
    public double adjust(PurchaseCardScore item, double value) {
        return value + (double) item.getEndsAt() * weight;
    }
}
