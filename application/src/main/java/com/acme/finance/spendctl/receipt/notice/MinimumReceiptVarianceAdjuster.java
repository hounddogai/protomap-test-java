package com.acme.finance.spendctl.receipt.notice;

public record MinimumReceiptVarianceAdjuster(double minimum) implements ReceiptVarianceModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(ReceiptVariance item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
