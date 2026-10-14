package com.acme.finance.spendctl.receipt.agreement;

public record CapScheduledReceiptAgreementAdjuster(double cap) implements ScheduledReceiptAgreementAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(ScheduledReceiptAgreement item, double value) {
        return Math.min(value, cap);
    }
}
