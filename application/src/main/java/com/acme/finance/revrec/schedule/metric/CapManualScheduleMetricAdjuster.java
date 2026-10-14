package com.acme.finance.revrec.schedule.metric;

public record CapManualScheduleMetricAdjuster(double cap) implements ManualScheduleMetricModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(ManualScheduleMetric item, double value) {
        return Math.min(value, cap);
    }
}
