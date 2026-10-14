package com.acme.finance.leasing.renewal.claim;

public record RenewalClaimExposureOffsetAdjuster(double weight) implements RenewalClaimStep {
    @Override
    public String describe() {
        return String.format("plus exposure times %s", weight);
    }

    @Override
    public double adjust(RenewalClaim item, double value) {
        return value + item.getExposure() * weight;
    }
}
