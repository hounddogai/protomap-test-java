package com.acme.finance.spendctl.receipt.request;

public record MinimumRegionalReceiptRuleAdjuster(double minimum) implements RegionalReceiptRuleStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(RegionalReceiptRule item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
