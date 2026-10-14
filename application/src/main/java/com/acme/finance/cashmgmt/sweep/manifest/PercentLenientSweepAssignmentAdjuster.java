package com.acme.finance.cashmgmt.sweep.manifest;

public record PercentLenientSweepAssignmentAdjuster(double percent) implements LenientSweepAssignmentFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(LenientSweepAssignment item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
