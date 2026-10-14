package com.acme.finance.taxops.provision.exception;

public record CapRegionalProvisionExceptionAdjuster(double cap) implements RegionalProvisionExceptionAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(RegionalProvisionException item, double value) {
        return Math.min(value, cap);
    }
}
