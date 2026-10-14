package com.acme.finance.revrec.schedule.schedulenotice;

public record MinimumScheduleEntryAdjuster(double minimum) implements ScheduleEntryFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(ScheduleEntry item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
