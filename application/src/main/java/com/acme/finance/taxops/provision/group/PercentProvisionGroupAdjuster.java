package com.acme.finance.taxops.provision.group;

public record PercentProvisionGroupAdjuster(double percent) implements ProvisionGroupAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(ProvisionGroup item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
