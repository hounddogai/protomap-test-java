package com.acme.finance.spendctl.purchasecard.adjustment;

public record MinimumScheduledPurchaseCardBundleAdjuster(double minimum) implements ScheduledPurchaseCardBundleFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(ScheduledPurchaseCardBundle item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
