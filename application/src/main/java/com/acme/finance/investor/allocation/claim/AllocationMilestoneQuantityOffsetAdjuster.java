package com.acme.finance.investor.allocation.claim;

public record AllocationMilestoneQuantityOffsetAdjuster(double weight) implements AllocationMilestoneStep {
    @Override
    public String describe() {
        return String.format("plus quantity times %s", weight);
    }

    @Override
    public double adjust(AllocationMilestone item, double value) {
        return value + (double) item.getQuantity() * weight;
    }
}
