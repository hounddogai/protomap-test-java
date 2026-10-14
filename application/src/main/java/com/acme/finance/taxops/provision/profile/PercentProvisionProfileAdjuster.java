package com.acme.finance.taxops.provision.profile;

public record PercentProvisionProfileAdjuster(double percent) implements ProvisionProfileFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(ProvisionProfile item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
