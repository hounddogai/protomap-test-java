package com.acme.finance.taxops.provision.agreement;

public record CapProvisionMappingAdjuster(double cap) implements ProvisionMappingFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(ProvisionMapping item, double value) {
        return Math.min(value, cap);
    }
}
