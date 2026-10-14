package com.acme.finance.leasing.rightofuse.proposal;

public record CapAdaptiveRightOfUseScheduleAdjuster(double cap) implements AdaptiveRightOfUseScheduleStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(AdaptiveRightOfUseSchedule item, double value) {
        return Math.min(value, cap);
    }
}
