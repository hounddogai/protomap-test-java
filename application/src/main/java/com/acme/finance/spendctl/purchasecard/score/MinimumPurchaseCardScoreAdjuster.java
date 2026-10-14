package com.acme.finance.spendctl.purchasecard.score;

public record MinimumPurchaseCardScoreAdjuster(double minimum) implements PurchaseCardScoreAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(PurchaseCardScore item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
