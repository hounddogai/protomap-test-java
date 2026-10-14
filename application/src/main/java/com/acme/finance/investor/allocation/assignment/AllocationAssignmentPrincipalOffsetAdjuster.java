package com.acme.finance.investor.allocation.assignment;

public record AllocationAssignmentPrincipalOffsetAdjuster(double weight) implements AllocationAssignmentAdjuster {
    @Override
    public String describe() {
        return String.format("plus principal times %s", weight);
    }

    @Override
    public double adjust(AllocationAssignment item, double value) {
        return value + item.getPrincipal() * weight;
    }
}
