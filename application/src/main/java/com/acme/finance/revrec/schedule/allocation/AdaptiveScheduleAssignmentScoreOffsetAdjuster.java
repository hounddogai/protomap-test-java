package com.acme.finance.revrec.schedule.allocation;

public record AdaptiveScheduleAssignmentScoreOffsetAdjuster(double weight) implements AdaptiveScheduleAssignmentFactor {
    @Override
    public String describe() {
        return String.format("plus score times %s", weight);
    }

    @Override
    public double adjust(AdaptiveScheduleAssignment item, double value) {
        return value + item.getScore() * weight;
    }
}
