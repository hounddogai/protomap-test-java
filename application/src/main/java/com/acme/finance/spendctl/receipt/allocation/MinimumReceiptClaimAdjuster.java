package com.acme.finance.spendctl.receipt.allocation;

public record MinimumReceiptClaimAdjuster(double minimum) implements ReceiptClaimFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(ReceiptClaim item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
