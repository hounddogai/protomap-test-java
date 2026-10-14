package com.acme.finance.revrec.schedule.claim;

public record ScheduledScheduleAssignmentCapacityOffsetAdjuster(
        double weight) implements ScheduledScheduleAssignmentModifier {
    @Override
    public String describe() {
        return String.format("plus capacity times %s", weight);
    }

    @Override
    public double adjust(ScheduledScheduleAssignment item, double value) {
        return value + (double) item.getCapacity() * weight;
    }
}
