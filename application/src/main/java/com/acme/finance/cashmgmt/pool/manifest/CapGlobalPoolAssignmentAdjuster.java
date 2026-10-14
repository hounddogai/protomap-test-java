package com.acme.finance.cashmgmt.pool.manifest;

public record CapGlobalPoolAssignmentAdjuster(double cap) implements GlobalPoolAssignmentFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(GlobalPoolAssignment item, double value) {
        return Math.min(value, cap);
    }
}
