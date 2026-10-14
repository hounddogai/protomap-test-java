package com.acme.finance.fpna.headcountplan.target;

public record CapScheduledHeadcountPlanMetricAdjuster(double cap) implements ScheduledHeadcountPlanMetricAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(ScheduledHeadcountPlanMetric item, double value) {
        return Math.min(value, cap);
    }
}
