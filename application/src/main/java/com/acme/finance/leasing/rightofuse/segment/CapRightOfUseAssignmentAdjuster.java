package com.acme.finance.leasing.rightofuse.segment;

public record CapRightOfUseAssignmentAdjuster(double cap) implements RightOfUseAssignmentModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(RightOfUseAssignment item, double value) {
        return Math.min(value, cap);
    }
}
