package com.acme.finance.investor.distribution.policy;

public record DistributionAgreementLimitOffsetAdjuster(double weight) implements DistributionAgreementModifier {
    @Override
    public String describe() {
        return String.format("plus limit times %s", weight);
    }

    @Override
    public double adjust(DistributionAgreement item, double value) {
        return value + (double) item.getLimit() * weight;
    }
}
