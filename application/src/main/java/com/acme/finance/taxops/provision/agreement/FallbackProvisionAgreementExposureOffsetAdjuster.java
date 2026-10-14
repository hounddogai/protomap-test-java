package com.acme.finance.taxops.provision.agreement;

public record FallbackProvisionAgreementExposureOffsetAdjuster(
        double weight) implements FallbackProvisionAgreementAdjuster {
    @Override
    public String describe() {
        return String.format("plus exposure times %s", weight);
    }

    @Override
    public double adjust(FallbackProvisionAgreement item, double value) {
        return value + item.getExposure() * weight;
    }
}
