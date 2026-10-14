package com.acme.finance.spendctl.receipt.notice;

public record MinimumDefaultReceiptTemplateAdjuster(double minimum) implements DefaultReceiptTemplateStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(DefaultReceiptTemplate item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
