package com.acme.finance.taxops.nexus.adjustment;

public record CapDefaultNexusAdjustmentAdjuster(double cap) implements DefaultNexusAdjustmentFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(DefaultNexusAdjustment item, double value) {
        return Math.min(value, cap);
    }
}
