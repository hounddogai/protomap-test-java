package com.acme.finance.closeops.elimination.preference;

public record MinimumEliminationAssignmentAdjuster(double minimum) implements EliminationAssignmentAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(EliminationAssignment item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
