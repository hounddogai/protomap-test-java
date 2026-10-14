package com.acme.finance.taxops.nexus.threshold;

public record TieredNexusProfilePrincipalOffsetAdjuster(double weight) implements TieredNexusProfileModifier {
    @Override
    public String describe() {
        return String.format("plus principal times %s", weight);
    }

    @Override
    public double adjust(TieredNexusProfile item, double value) {
        return value + item.getPrincipal() * weight;
    }
}
