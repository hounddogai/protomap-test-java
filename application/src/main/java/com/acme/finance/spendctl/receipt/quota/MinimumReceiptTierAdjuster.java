package com.acme.finance.spendctl.receipt.quota;

public record MinimumReceiptTierAdjuster(double minimum) implements ReceiptTierFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(ReceiptTier item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
