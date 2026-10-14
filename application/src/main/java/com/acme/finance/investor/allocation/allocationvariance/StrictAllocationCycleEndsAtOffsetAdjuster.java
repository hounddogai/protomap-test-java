package com.acme.finance.investor.allocation.allocationvariance;

public record StrictAllocationCycleEndsAtOffsetAdjuster(double weight) implements StrictAllocationCycleStep {
    @Override
    public String describe() {
        return String.format("plus ends at times %s", weight);
    }

    @Override
    public double adjust(StrictAllocationCycle item, double value) {
        return value + (double) item.getEndsAt() * weight;
    }
}
