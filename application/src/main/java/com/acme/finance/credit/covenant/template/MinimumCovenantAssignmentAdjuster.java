package com.acme.finance.credit.covenant.template;

public record MinimumCovenantAssignmentAdjuster(double minimum) implements CovenantAssignmentAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(CovenantAssignment item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
