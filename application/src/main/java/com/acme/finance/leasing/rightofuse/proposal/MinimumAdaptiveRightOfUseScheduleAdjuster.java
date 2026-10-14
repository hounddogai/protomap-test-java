package com.acme.finance.leasing.rightofuse.proposal;

public record MinimumAdaptiveRightOfUseScheduleAdjuster(double minimum) implements AdaptiveRightOfUseScheduleStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(AdaptiveRightOfUseSchedule item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
