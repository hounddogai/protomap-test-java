package com.acme.finance.spendctl.purchasecard.tier;

public record MinimumPurchaseCardExceptionAdjuster(double minimum) implements PurchaseCardExceptionFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(PurchaseCardException item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
