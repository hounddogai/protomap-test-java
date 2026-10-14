package com.acme.finance.leasing.rightofuse.assignment;

public record ManualRightOfUseAssignmentExposureOffsetAdjuster(
        double weight) implements ManualRightOfUseAssignmentFactor {
    @Override
    public String describe() {
        return String.format("plus exposure times %s", weight);
    }

    @Override
    public double adjust(ManualRightOfUseAssignment item, double value) {
        return value + item.getExposure() * weight;
    }
}
