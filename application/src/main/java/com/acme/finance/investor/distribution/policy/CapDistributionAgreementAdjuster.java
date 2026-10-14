package com.acme.finance.investor.distribution.policy;

public record CapDistributionAgreementAdjuster(double cap) implements DistributionAgreementModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(DistributionAgreement item, double value) {
        return Math.min(value, cap);
    }
}
