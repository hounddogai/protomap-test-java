package com.acme.finance.cashmgmt.sweep.manifest;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingLenientSweepAssignmentAdjuster(double step) implements LenientSweepAssignmentFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(LenientSweepAssignment item, double value) {
        return Numbers.roundTo(value, step);
    }
}
