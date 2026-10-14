package com.acme.finance.revrec.schedule.summary;

public record MinimumScheduleMetricAdjuster(double minimum) implements ScheduleMetricFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(ScheduleMetric item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
