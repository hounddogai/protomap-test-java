package com.acme.finance.spendctl.receipt.batch;

public record MinimumLenientReceiptVarianceAdjuster(double minimum) implements LenientReceiptVarianceAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(LenientReceiptVariance item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
