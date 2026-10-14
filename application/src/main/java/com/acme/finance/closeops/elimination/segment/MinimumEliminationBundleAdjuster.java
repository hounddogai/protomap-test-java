package com.acme.finance.closeops.elimination.segment;

public record MinimumEliminationBundleAdjuster(double minimum) implements EliminationBundleModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(EliminationBundle item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
