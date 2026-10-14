package com.acme.finance.leasing.renewal.draft;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingDefaultRenewalAssignmentAdjuster(double step) implements DefaultRenewalAssignmentModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(DefaultRenewalAssignment item, double value) {
        return Numbers.roundTo(value, step);
    }
}
