package com.acme.finance.revrec.schedule.agreement;

public record ScheduleAssignmentRevisionOffsetAdjuster(double weight) implements ScheduleAssignmentModifier {
    @Override
    public String describe() {
        return String.format("plus revision times %s", weight);
    }

    @Override
    public double adjust(ScheduleAssignment item, double value) {
        return value + (double) item.getRevision() * weight;
    }
}
