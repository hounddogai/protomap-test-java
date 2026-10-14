package com.acme.finance.cashmgmt.sweep.sweepcycle;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingSweepAssignmentAdjuster(double step) implements SweepAssignmentAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(SweepAssignment item, double value) {
        return Numbers.roundTo(value, step);
    }
}
