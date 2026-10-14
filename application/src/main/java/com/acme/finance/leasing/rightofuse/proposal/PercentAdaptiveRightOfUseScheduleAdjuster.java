package com.acme.finance.leasing.rightofuse.proposal;

public record PercentAdaptiveRightOfUseScheduleAdjuster(double percent) implements AdaptiveRightOfUseScheduleStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(AdaptiveRightOfUseSchedule item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
