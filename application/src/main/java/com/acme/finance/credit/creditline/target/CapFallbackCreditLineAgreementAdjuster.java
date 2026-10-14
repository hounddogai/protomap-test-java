package com.acme.finance.credit.creditline.target;

public record CapFallbackCreditLineAgreementAdjuster(double cap) implements FallbackCreditLineAgreementAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(FallbackCreditLineAgreement item, double value) {
        return Math.min(value, cap);
    }
}
