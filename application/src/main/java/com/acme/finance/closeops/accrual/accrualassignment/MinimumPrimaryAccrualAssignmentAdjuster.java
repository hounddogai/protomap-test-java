package com.acme.finance.closeops.accrual.accrualassignment;

public record MinimumPrimaryAccrualAssignmentAdjuster(double minimum) implements PrimaryAccrualAssignmentStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(PrimaryAccrualAssignment item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
