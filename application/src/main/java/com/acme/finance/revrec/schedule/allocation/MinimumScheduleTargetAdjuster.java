package com.acme.finance.revrec.schedule.allocation;

public record MinimumScheduleTargetAdjuster(double minimum) implements ScheduleTargetModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(ScheduleTarget item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
