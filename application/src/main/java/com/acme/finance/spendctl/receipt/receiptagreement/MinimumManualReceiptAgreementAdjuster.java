package com.acme.finance.spendctl.receipt.receiptagreement;

public record MinimumManualReceiptAgreementAdjuster(double minimum) implements ManualReceiptAgreementStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(ManualReceiptAgreement item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
