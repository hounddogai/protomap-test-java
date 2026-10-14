package com.acme.finance.credit.creditline.profile;

public record CapLegacyCreditLineAgreementAdjuster(double cap) implements LegacyCreditLineAgreementStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(LegacyCreditLineAgreement item, double value) {
        return Math.min(value, cap);
    }
}
