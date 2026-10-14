package com.acme.finance.taxops.provision.provisionprofile;

public record CapPendingProvisionProfileAdjuster(double cap) implements PendingProvisionProfileAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(PendingProvisionProfile item, double value) {
        return Math.min(value, cap);
    }
}
