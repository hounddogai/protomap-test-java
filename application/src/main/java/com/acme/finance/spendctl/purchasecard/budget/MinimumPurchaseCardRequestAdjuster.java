package com.acme.finance.spendctl.purchasecard.budget;

public record MinimumPurchaseCardRequestAdjuster(double minimum) implements PurchaseCardRequestAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(PurchaseCardRequest item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
