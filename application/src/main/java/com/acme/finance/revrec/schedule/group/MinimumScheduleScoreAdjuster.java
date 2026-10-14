package com.acme.finance.revrec.schedule.group;

public record MinimumScheduleScoreAdjuster(double minimum) implements ScheduleScoreFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(ScheduleScore item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
