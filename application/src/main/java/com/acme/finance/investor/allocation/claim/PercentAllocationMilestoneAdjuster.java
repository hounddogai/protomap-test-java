package com.acme.finance.investor.allocation.claim;

public record PercentAllocationMilestoneAdjuster(double percent) implements AllocationMilestoneStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(AllocationMilestone item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
