package com.acme.finance.taxops.provision.window;

public record CapProvisionPolicyAdjuster(double cap) implements ProvisionPolicyStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(ProvisionPolicy item, double value) {
        return Math.min(value, cap);
    }
}
