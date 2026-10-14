package com.acme.finance.spendctl.receipt.batch;

public record MinimumDefaultReceiptBundleAdjuster(double minimum) implements DefaultReceiptBundleModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(DefaultReceiptBundle item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
