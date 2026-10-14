package com.acme.finance.taxops.provision.checkpoint;

public record CapProvisionTierAdjuster(double cap) implements ProvisionTierAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(ProvisionTier item, double value) {
        return Math.min(value, cap);
    }
}
