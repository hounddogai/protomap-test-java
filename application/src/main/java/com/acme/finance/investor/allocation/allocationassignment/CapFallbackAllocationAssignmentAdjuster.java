package com.acme.finance.investor.allocation.allocationassignment;

public record CapFallbackAllocationAssignmentAdjuster(double cap) implements FallbackAllocationAssignmentFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(FallbackAllocationAssignment item, double value) {
        return Math.min(value, cap);
    }
}
