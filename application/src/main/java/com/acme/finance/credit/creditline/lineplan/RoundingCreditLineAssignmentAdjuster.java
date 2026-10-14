package com.acme.finance.credit.creditline.lineplan;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingCreditLineAssignmentAdjuster(double step) implements CreditLineAssignmentFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(CreditLineAssignment item, double value) {
        return Numbers.roundTo(value, step);
    }
}
