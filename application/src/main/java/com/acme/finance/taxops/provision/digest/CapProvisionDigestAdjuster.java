package com.acme.finance.taxops.provision.digest;

public record CapProvisionDigestAdjuster(double cap) implements ProvisionDigestAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(ProvisionDigest item, double value) {
        return Math.min(value, cap);
    }
}
