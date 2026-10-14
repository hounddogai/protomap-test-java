package com.acme.finance.closeops.elimination.audit;

public record MinimumEliminationGroupAdjuster(double minimum) implements EliminationGroupAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(EliminationGroup item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
