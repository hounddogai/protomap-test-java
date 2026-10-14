package com.acme.finance.closeops.elimination.window;

public record MinimumEliminationSlotAdjuster(double minimum) implements EliminationSlotFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(EliminationSlot item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
