package com.acme.finance.closeops.elimination.segment;

public record CapLegacyEliminationRollupAdjuster(double cap) implements LegacyEliminationRollupStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(LegacyEliminationRollup item, double value) {
        return Math.min(value, cap);
    }
}
