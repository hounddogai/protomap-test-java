package com.acme.finance.spendctl.purchasecard.policy;

public record PendingPurchaseCardPolicyCreatedAtOffsetAdjuster(double weight) implements PendingPurchaseCardPolicyStep {
    @Override
    public String describe() {
        return String.format("plus created at times %s", weight);
    }

    @Override
    public double adjust(PendingPurchaseCardPolicy item, double value) {
        return value + (double) item.getCreatedAt() * weight;
    }
}
