package com.acme.finance.cashmgmt.cashposition.template;

public record CapCashPositionAssignmentAdjuster(double cap) implements CashPositionAssignmentStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(CashPositionAssignment item, double value) {
        return Math.min(value, cap);
    }
}
