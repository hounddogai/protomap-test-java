package com.acme.finance.fpna.headcountplan.target;

public record ScheduledHeadcountPlanMetricDurationMinutesOffsetAdjuster(
        double weight) implements ScheduledHeadcountPlanMetricAdjuster {
    @Override
    public String describe() {
        return String.format("plus duration minutes times %s", weight);
    }

    @Override
    public double adjust(ScheduledHeadcountPlanMetric item, double value) {
        return value + (double) item.getDurationMinutes() * weight;
    }
}
