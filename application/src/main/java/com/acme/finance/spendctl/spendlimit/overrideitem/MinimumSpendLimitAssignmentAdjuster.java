package com.acme.finance.spendctl.spendlimit.overrideitem;

public record MinimumSpendLimitAssignmentAdjuster(double minimum) implements SpendLimitAssignmentFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(SpendLimitAssignment item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
