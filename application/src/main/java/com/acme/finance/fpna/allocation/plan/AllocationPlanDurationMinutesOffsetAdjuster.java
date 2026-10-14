package com.acme.finance.fpna.allocation.plan;

public record AllocationPlanDurationMinutesOffsetAdjuster(double weight) implements AllocationPlanModifier {
    @Override
    public String describe() {
        return String.format("plus duration minutes times %s", weight);
    }

    @Override
    public double adjust(AllocationPlan item, double value) {
        return value + (double) item.getDurationMinutes() * weight;
    }
}
