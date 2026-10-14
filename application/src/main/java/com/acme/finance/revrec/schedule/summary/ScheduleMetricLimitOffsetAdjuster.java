package com.acme.finance.revrec.schedule.summary;

public record ScheduleMetricLimitOffsetAdjuster(double weight) implements ScheduleMetricFactor {
    @Override
    public String describe() {
        return String.format("plus limit times %s", weight);
    }

    @Override
    public double adjust(ScheduleMetric item, double value) {
        return value + (double) item.getLimit() * weight;
    }
}
