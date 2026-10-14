package com.acme.finance.revrec.schedule.agreement;

public record CapScheduleAssignmentAdjuster(double cap) implements ScheduleAssignmentModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(ScheduleAssignment item, double value) {
        return Math.min(value, cap);
    }
}
