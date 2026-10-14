package com.acme.finance.revrec.schedule.variance;

public record CapScheduleVarianceAdjuster(double cap) implements ScheduleVarianceModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(ScheduleVariance item, double value) {
        return Math.min(value, cap);
    }
}
