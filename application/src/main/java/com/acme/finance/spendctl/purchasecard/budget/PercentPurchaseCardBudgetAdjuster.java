package com.acme.finance.spendctl.purchasecard.budget;

public record PercentPurchaseCardBudgetAdjuster(double percent) implements PurchaseCardBudgetAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(PurchaseCardBudget item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
