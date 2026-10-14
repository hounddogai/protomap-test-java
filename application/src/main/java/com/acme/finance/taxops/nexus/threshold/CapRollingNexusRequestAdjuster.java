package com.acme.finance.taxops.nexus.threshold;

public record CapRollingNexusRequestAdjuster(double cap) implements RollingNexusRequestFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(RollingNexusRequest item, double value) {
        return Math.min(value, cap);
    }
}
