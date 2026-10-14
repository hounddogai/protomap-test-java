package com.acme.finance.leasing.rightofuse.assignment;

public record PercentManualRightOfUseAssignmentAdjuster(double percent) implements ManualRightOfUseAssignmentFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(ManualRightOfUseAssignment item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
