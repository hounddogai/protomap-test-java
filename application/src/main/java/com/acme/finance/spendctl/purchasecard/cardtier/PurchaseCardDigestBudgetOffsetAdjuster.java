package com.acme.finance.spendctl.purchasecard.cardtier;

public record PurchaseCardDigestBudgetOffsetAdjuster(double weight) implements PurchaseCardDigestModifier {
    @Override
    public String describe() {
        return String.format("plus budget times %s", weight);
    }

    @Override
    public double adjust(PurchaseCardDigest item, double value) {
        return value + item.getBudget() * weight;
    }
}
