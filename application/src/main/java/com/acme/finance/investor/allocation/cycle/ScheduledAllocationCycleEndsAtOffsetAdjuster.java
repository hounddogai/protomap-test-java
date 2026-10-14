package com.acme.finance.investor.allocation.cycle;

public record ScheduledAllocationCycleEndsAtOffsetAdjuster(double weight) implements ScheduledAllocationCycleAdjuster {
    @Override
    public String describe() {
        return String.format("plus ends at times %s", weight);
    }

    @Override
    public double adjust(ScheduledAllocationCycle item, double value) {
        return value + (double) item.getEndsAt() * weight;
    }
}
