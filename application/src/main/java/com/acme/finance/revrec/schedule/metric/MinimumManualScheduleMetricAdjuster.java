package com.acme.finance.revrec.schedule.metric;

public record MinimumManualScheduleMetricAdjuster(double minimum) implements ManualScheduleMetricModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(ManualScheduleMetric item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
