package com.acme.finance.spendctl.receipt.receiptscore;

public record MinimumPrimaryReceiptScoreAdjuster(double minimum) implements PrimaryReceiptScoreModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(PrimaryReceiptScore item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
