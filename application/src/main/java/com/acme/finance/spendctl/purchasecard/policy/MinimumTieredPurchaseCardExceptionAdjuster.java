package com.acme.finance.spendctl.purchasecard.policy;

public record MinimumTieredPurchaseCardExceptionAdjuster(
        double minimum) implements TieredPurchaseCardExceptionAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(TieredPurchaseCardException item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
