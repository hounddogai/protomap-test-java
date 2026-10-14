package com.acme.finance.revrec.schedule.claim;

public record MinimumScheduleClaimAdjuster(double minimum) implements ScheduleClaimStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(ScheduleClaim item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
