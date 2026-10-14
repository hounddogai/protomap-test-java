package com.acme.finance.cashmgmt.sweep.sweepcycle;

public record MinimumSweepAssignmentAdjuster(double minimum) implements SweepAssignmentAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(SweepAssignment item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
