package com.acme.finance.revrec.schedule.group;

public record MinimumScheduleGroupAdjuster(double minimum) implements ScheduleGroupStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(ScheduleGroup item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
