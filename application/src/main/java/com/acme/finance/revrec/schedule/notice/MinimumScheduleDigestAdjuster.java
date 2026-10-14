package com.acme.finance.revrec.schedule.notice;

public record MinimumScheduleDigestAdjuster(double minimum) implements ScheduleDigestFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(ScheduleDigest item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
