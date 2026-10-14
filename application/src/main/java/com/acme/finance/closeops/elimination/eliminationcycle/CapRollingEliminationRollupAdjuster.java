package com.acme.finance.closeops.elimination.eliminationcycle;

public record CapRollingEliminationRollupAdjuster(double cap) implements RollingEliminationRollupAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(RollingEliminationRollup item, double value) {
        return Math.min(value, cap);
    }
}
