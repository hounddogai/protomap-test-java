package com.acme.finance.cashmgmt.cashposition.quota;

public record CapDefaultCashPositionAssignmentAdjuster(double cap) implements DefaultCashPositionAssignmentModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(DefaultCashPositionAssignment item, double value) {
        return Math.min(value, cap);
    }
}
