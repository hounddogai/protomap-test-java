package com.acme.finance.spendctl.purchasecard.budget;

public record MinimumPurchaseCardGroupAdjuster(double minimum) implements PurchaseCardGroupStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(PurchaseCardGroup item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
