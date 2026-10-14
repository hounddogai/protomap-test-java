package com.acme.finance.cashmgmt.sweep.manifest;

public record LenientSweepAssignmentAttemptsOffsetAdjuster(double weight) implements LenientSweepAssignmentFactor {
    @Override
    public String describe() {
        return String.format("plus attempts times %s", weight);
    }

    @Override
    public double adjust(LenientSweepAssignment item, double value) {
        return value + (double) item.getAttempts() * weight;
    }
}
