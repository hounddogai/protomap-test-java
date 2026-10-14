package com.acme.finance.cashmgmt.cashposition.template;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingCashPositionAssignmentAdjuster(double step) implements CashPositionAssignmentStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(CashPositionAssignment item, double value) {
        return Numbers.roundTo(value, step);
    }
}
