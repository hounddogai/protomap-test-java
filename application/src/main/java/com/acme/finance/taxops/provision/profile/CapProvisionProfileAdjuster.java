package com.acme.finance.taxops.provision.profile;

public record CapProvisionProfileAdjuster(double cap) implements ProvisionProfileFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(ProvisionProfile item, double value) {
        return Math.min(value, cap);
    }
}
