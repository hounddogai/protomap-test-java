package com.acme.finance.taxops.nexus.threshold;

public record CapTieredNexusProfileAdjuster(double cap) implements TieredNexusProfileModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(TieredNexusProfile item, double value) {
        return Math.min(value, cap);
    }
}
