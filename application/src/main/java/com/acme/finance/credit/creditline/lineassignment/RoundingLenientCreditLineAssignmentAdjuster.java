package com.acme.finance.credit.creditline.lineassignment;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingLenientCreditLineAssignmentAdjuster(double step) implements LenientCreditLineAssignmentFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(LenientCreditLineAssignment item, double value) {
        return Numbers.roundTo(value, step);
    }
}
