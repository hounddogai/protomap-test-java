package com.acme.finance.cashmgmt.pool.budget;

public record CapPoolAssignmentAdjuster(double cap) implements PoolAssignmentFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(PoolAssignment item, double value) {
        return Math.min(value, cap);
    }
}
