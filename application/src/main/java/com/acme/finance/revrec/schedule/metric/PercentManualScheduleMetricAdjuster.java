package com.acme.finance.revrec.schedule.metric;

public record PercentManualScheduleMetricAdjuster(double percent) implements ManualScheduleMetricModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(ManualScheduleMetric item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
