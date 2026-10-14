package com.acme.finance.spendctl.receipt.baseline;

public record MinimumReceiptBaselineAdjuster(double minimum) implements ReceiptBaselineModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(ReceiptBaseline item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
