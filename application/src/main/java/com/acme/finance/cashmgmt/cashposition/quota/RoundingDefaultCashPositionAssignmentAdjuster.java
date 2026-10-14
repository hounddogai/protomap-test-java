package com.acme.finance.cashmgmt.cashposition.quota;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingDefaultCashPositionAssignmentAdjuster(
        double step) implements DefaultCashPositionAssignmentModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(DefaultCashPositionAssignment item, double value) {
        return Numbers.roundTo(value, step);
    }
}
