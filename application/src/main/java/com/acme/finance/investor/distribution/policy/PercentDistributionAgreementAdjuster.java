package com.acme.finance.investor.distribution.policy;

public record PercentDistributionAgreementAdjuster(double percent) implements DistributionAgreementModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(DistributionAgreement item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
