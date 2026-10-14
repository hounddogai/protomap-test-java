package com.acme.finance.taxops.provision.agreement;

public record PercentFallbackProvisionAgreementAdjuster(double percent) implements FallbackProvisionAgreementAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(FallbackProvisionAgreement item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
