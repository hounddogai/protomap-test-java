package com.acme.finance.leasing.rightofuse.rollup;

public record PercentScheduledRightOfUseAssignmentAdjuster(
        double percent) implements ScheduledRightOfUseAssignmentAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(ScheduledRightOfUseAssignment item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
