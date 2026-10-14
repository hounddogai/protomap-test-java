package com.acme.finance.spendctl.receipt.request;

public record MinimumAdaptiveReceiptRequestAdjuster(double minimum) implements AdaptiveReceiptRequestStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(AdaptiveReceiptRequest item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
