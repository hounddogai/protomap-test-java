package com.acme.finance.revrec.schedule.allocation;

public record CapAdaptiveScheduleAssignmentAdjuster(double cap) implements AdaptiveScheduleAssignmentFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(AdaptiveScheduleAssignment item, double value) {
        return Math.min(value, cap);
    }
}
