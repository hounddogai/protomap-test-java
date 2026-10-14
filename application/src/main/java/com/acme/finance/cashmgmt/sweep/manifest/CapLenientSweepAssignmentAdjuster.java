package com.acme.finance.cashmgmt.sweep.manifest;

public record CapLenientSweepAssignmentAdjuster(double cap) implements LenientSweepAssignmentFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(LenientSweepAssignment item, double value) {
        return Math.min(value, cap);
    }
}
