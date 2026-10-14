package com.acme.finance.investor.nav.budget;

public record MinimumNavScheduleAdjuster(double minimum) implements NavScheduleAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(NavSchedule item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
