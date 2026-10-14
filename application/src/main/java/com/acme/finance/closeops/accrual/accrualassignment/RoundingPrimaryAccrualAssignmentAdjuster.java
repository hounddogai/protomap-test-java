package com.acme.finance.closeops.accrual.accrualassignment;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingPrimaryAccrualAssignmentAdjuster(double step) implements PrimaryAccrualAssignmentStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(PrimaryAccrualAssignment item, double value) {
        return Numbers.roundTo(value, step);
    }
}
