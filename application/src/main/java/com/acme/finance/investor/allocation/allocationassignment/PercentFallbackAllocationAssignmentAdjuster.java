package com.acme.finance.investor.allocation.allocationassignment;

public record PercentFallbackAllocationAssignmentAdjuster(
        double percent) implements FallbackAllocationAssignmentFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(FallbackAllocationAssignment item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
