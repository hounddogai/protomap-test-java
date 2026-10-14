package com.acme.finance.spendctl.purchasecard.budget;

public record CapPurchaseCardBudgetAdjuster(double cap) implements PurchaseCardBudgetAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(PurchaseCardBudget item, double value) {
        return Math.min(value, cap);
    }
}
