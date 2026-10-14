package com.acme.finance.spendctl.purchasecard.weightedcardtier;

public record MinimumAdaptivePurchaseCardExceptionAdjuster(
        double minimum) implements AdaptivePurchaseCardExceptionAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(AdaptivePurchaseCardException item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
