package com.acme.finance.revrec.schedule.schedulenotice;

public record MinimumDefaultScheduleMilestoneAdjuster(double minimum) implements DefaultScheduleMilestoneAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(DefaultScheduleMilestone item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
