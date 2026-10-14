package com.acme.finance.closeops.periodclose.rule;

public record MinimumPeriodCloseAssignmentAdjuster(double minimum) implements PeriodCloseAssignmentModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(PeriodCloseAssignment item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
