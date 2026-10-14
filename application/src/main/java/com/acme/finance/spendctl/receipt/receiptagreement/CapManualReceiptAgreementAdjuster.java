package com.acme.finance.spendctl.receipt.receiptagreement;

public record CapManualReceiptAgreementAdjuster(double cap) implements ManualReceiptAgreementStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(ManualReceiptAgreement item, double value) {
        return Math.min(value, cap);
    }
}
