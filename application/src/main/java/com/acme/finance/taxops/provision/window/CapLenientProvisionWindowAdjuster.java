package com.acme.finance.taxops.provision.window;

public record CapLenientProvisionWindowAdjuster(double cap) implements LenientProvisionWindowAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(LenientProvisionWindow item, double value) {
        return Math.min(value, cap);
    }
}
