package com.acme.finance.cashmgmt.cashposition.template;

public record MinimumCashPositionAssignmentAdjuster(double minimum) implements CashPositionAssignmentStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(CashPositionAssignment item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
