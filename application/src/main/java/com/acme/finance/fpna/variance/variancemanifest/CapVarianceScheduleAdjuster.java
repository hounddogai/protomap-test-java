package com.acme.finance.fpna.variance.variancemanifest;

public record CapVarianceScheduleAdjuster(double cap) implements VarianceScheduleStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(VarianceSchedule item, double value) {
        return Math.min(value, cap);
    }
}
