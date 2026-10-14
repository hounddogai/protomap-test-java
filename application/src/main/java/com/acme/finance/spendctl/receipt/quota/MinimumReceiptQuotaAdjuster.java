package com.acme.finance.spendctl.receipt.quota;

public record MinimumReceiptQuotaAdjuster(double minimum) implements ReceiptQuotaStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(ReceiptQuota item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
