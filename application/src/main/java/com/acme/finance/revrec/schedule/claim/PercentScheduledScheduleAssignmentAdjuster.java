package com.acme.finance.revrec.schedule.claim;

public record PercentScheduledScheduleAssignmentAdjuster(
        double percent) implements ScheduledScheduleAssignmentModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(ScheduledScheduleAssignment item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
