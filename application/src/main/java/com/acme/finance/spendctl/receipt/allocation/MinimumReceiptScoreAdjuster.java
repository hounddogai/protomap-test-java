package com.acme.finance.spendctl.receipt.allocation;

public record MinimumReceiptScoreAdjuster(double minimum) implements ReceiptScoreAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(ReceiptScore item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
