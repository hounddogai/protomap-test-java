package com.acme.finance.spendctl.receipt.draft;

public record MinimumReceiptProfileAdjuster(double minimum) implements ReceiptProfileFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(ReceiptProfile item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
