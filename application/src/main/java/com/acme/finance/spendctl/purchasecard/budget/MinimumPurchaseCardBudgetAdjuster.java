package com.acme.finance.spendctl.purchasecard.budget;

public record MinimumPurchaseCardBudgetAdjuster(double minimum) implements PurchaseCardBudgetAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(PurchaseCardBudget item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
