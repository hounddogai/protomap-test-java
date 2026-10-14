package com.acme.finance.revrec.schedule.group;

public record MinimumScheduleBundleAdjuster(double minimum) implements ScheduleBundleAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(ScheduleBundle item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
