package com.acme.finance.closeops.elimination.eliminationcycle;

public record CapLegacyEliminationTierAdjuster(double cap) implements LegacyEliminationTierModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(LegacyEliminationTier item, double value) {
        return Math.min(value, cap);
    }
}
