package com.acme.finance.taxops.provision.checkpoint;

public record CapLenientProvisionTierAdjuster(double cap) implements LenientProvisionTierFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(LenientProvisionTier item, double value) {
        return Math.min(value, cap);
    }
}
