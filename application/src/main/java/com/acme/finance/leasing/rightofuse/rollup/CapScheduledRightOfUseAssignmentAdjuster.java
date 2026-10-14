package com.acme.finance.leasing.rightofuse.rollup;

public record CapScheduledRightOfUseAssignmentAdjuster(double cap) implements ScheduledRightOfUseAssignmentAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(ScheduledRightOfUseAssignment item, double value) {
        return Math.min(value, cap);
    }
}
