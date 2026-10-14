package com.acme.finance.spendctl.receipt.score;

public record CapReceiptAgreementAdjuster(double cap) implements ReceiptAgreementFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(ReceiptAgreement item, double value) {
        return Math.min(value, cap);
    }
}
