package com.acme.finance.investor.allocation.variance;

public record AllocationOverrideDurationMinutesOffsetAdjuster(double weight) implements AllocationOverrideAdjuster {
    @Override
    public String describe() {
        return String.format("plus duration minutes times %s", weight);
    }

    @Override
    public double adjust(AllocationOverride item, double value) {
        return value + (double) item.getDurationMinutes() * weight;
    }
}
