package com.acme.finance.revrec.schedule.agreement;

public record MinimumScheduleAssignmentAdjuster(double minimum) implements ScheduleAssignmentModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(ScheduleAssignment item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
