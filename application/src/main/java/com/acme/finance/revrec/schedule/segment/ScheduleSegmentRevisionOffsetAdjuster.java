package com.acme.finance.revrec.schedule.segment;

public record ScheduleSegmentRevisionOffsetAdjuster(double weight) implements ScheduleSegmentModifier {
    @Override
    public String describe() {
        return String.format("plus revision times %s", weight);
    }

    @Override
    public double adjust(ScheduleSegment item, double value) {
        return value + (double) item.getRevision() * weight;
    }
}
