package com.acme.finance.regreport.statutoryreturn.assignment;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingStatutoryReturnAssignmentAdjuster(double step) implements StatutoryReturnAssignmentStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(StatutoryReturnAssignment item, double value) {
        return Numbers.roundTo(value, step);
    }
}
