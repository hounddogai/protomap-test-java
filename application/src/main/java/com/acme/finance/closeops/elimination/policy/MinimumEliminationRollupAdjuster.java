package com.acme.finance.closeops.elimination.policy;

public record MinimumEliminationRollupAdjuster(double minimum) implements EliminationRollupAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(EliminationRollup item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
