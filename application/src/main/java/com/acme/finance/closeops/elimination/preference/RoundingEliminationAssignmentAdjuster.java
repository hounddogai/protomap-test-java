package com.acme.finance.closeops.elimination.preference;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingEliminationAssignmentAdjuster(double step) implements EliminationAssignmentAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(EliminationAssignment item, double value) {
        return Numbers.roundTo(value, step);
    }
}
