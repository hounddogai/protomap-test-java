package com.acme.finance.closeops.elimination.eliminationledger;

public record CapEliminationTierAdjuster(double cap) implements EliminationTierAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(EliminationTier item, double value) {
        return Math.min(value, cap);
    }
}
