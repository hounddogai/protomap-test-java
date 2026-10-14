package com.acme.finance.spendctl.purchasecard.quota;

public record MinimumPurchaseCardRecordAdjuster(double minimum) implements PurchaseCardRecordStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(PurchaseCardRecord item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
