package com.acme.finance.closeops.elimination.eliminationcycle;

public record MinimumRollingEliminationRollupAdjuster(double minimum) implements RollingEliminationRollupAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(RollingEliminationRollup item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
