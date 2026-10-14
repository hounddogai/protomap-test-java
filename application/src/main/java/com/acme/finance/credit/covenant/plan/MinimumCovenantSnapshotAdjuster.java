package com.acme.finance.credit.covenant.plan;

public record MinimumCovenantSnapshotAdjuster(double minimum) implements CovenantSnapshotModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(CovenantSnapshot item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
