package com.acme.finance.taxops.provision.schedule;

public record CapProvisionBundleAdjuster(double cap) implements ProvisionBundleModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(ProvisionBundle item, double value) {
        return Math.min(value, cap);
    }
}
