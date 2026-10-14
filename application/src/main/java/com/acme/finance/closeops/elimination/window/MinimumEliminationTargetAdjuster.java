package com.acme.finance.closeops.elimination.window;

public record MinimumEliminationTargetAdjuster(double minimum) implements EliminationTargetModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(EliminationTarget item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
