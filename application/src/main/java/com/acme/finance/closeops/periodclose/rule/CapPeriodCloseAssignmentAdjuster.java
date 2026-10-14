package com.acme.finance.closeops.periodclose.rule;

public record CapPeriodCloseAssignmentAdjuster(double cap) implements PeriodCloseAssignmentModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(PeriodCloseAssignment item, double value) {
        return Math.min(value, cap);
    }
}
