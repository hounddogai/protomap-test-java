package com.acme.finance.leasing.renewal.tier;

public record RenewalAgreementFloorValueOffsetAdjuster(double weight) implements RenewalAgreementStep {
    @Override
    public String describe() {
        return String.format("plus floor value times %s", weight);
    }

    @Override
    public double adjust(RenewalAgreement item, double value) {
        return value + item.getFloorValue() * weight;
    }
}
