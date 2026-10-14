package com.acme.finance.credit.creditline.profile;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingDefaultCreditLineAssignmentAdjuster(double step) implements DefaultCreditLineAssignmentStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(DefaultCreditLineAssignment item, double value) {
        return Numbers.roundTo(value, step);
    }
}
