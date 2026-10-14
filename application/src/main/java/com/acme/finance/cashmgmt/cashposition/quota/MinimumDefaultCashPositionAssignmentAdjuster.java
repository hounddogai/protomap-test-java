package com.acme.finance.cashmgmt.cashposition.quota;

public record MinimumDefaultCashPositionAssignmentAdjuster(
        double minimum) implements DefaultCashPositionAssignmentModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(DefaultCashPositionAssignment item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
