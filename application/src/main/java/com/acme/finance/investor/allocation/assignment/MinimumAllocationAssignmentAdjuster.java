package com.acme.finance.investor.allocation.assignment;

public record MinimumAllocationAssignmentAdjuster(double minimum) implements AllocationAssignmentAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(AllocationAssignment item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
