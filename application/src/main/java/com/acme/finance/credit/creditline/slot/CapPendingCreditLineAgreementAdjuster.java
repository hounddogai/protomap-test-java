package com.acme.finance.credit.creditline.slot;

public record CapPendingCreditLineAgreementAdjuster(double cap) implements PendingCreditLineAgreementFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(PendingCreditLineAgreement item, double value) {
        return Math.min(value, cap);
    }
}
