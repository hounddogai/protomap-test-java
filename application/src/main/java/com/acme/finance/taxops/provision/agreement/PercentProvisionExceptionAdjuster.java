package com.acme.finance.taxops.provision.agreement;

public record PercentProvisionExceptionAdjuster(double percent) implements ProvisionExceptionAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(ProvisionException item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
