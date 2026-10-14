package com.acme.finance.taxops.provision.provisionprofile;

public record CapLenientProvisionBundleAdjuster(double cap) implements LenientProvisionBundleModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(LenientProvisionBundle item, double value) {
        return Math.min(value, cap);
    }
}
