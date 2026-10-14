package com.acme.finance.taxops.provision.group;

public record CapProvisionGroupAdjuster(double cap) implements ProvisionGroupAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(ProvisionGroup item, double value) {
        return Math.min(value, cap);
    }
}
