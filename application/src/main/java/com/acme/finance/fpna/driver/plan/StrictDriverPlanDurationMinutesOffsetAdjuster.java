package com.acme.finance.fpna.driver.plan;

public record StrictDriverPlanDurationMinutesOffsetAdjuster(double weight) implements StrictDriverPlanFactor {
    @Override
    public String describe() {
        return String.format("plus duration minutes times %s", weight);
    }

    @Override
    public double adjust(StrictDriverPlan item, double value) {
        return value + (double) item.getDurationMinutes() * weight;
    }
}
