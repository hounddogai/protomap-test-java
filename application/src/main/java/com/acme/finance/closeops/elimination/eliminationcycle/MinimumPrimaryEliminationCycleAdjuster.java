package com.acme.finance.closeops.elimination.eliminationcycle;

public record MinimumPrimaryEliminationCycleAdjuster(double minimum) implements PrimaryEliminationCycleStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(PrimaryEliminationCycle item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
