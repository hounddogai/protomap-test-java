package com.acme.finance.leasing.rightofuse.assignment;

public record MinimumManualRightOfUseAssignmentAdjuster(double minimum) implements ManualRightOfUseAssignmentFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(ManualRightOfUseAssignment item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
