package com.acme.finance.spendctl.receipt.agreement;

public record MinimumScheduledReceiptAgreementAdjuster(double minimum) implements ScheduledReceiptAgreementAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(ScheduledReceiptAgreement item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
