package com.acme.finance.fpna.planversion.rollup;

public record PlanVersionAssignmentDurationMinutesOffsetAdjuster(
        double weight) implements PlanVersionAssignmentModifier {
    @Override
    public String describe() {
        return String.format("plus duration minutes times %s", weight);
    }

    @Override
    public double adjust(PlanVersionAssignment item, double value) {
        return value + (double) item.getDurationMinutes() * weight;
    }
}
