package com.acme.finance.fpna.variance.template;

public record CapRegionalVarianceAgreementAdjuster(double cap) implements RegionalVarianceAgreementStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(RegionalVarianceAgreement item, double value) {
        return Math.min(value, cap);
    }
}
