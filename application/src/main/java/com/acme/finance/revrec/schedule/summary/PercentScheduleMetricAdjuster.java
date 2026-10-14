package com.acme.finance.revrec.schedule.summary;

public record PercentScheduleMetricAdjuster(double percent) implements ScheduleMetricFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(ScheduleMetric item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
