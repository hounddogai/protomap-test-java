package com.acme.finance.closeops.accrual.accrualassignment;

public record CapPrimaryAccrualAssignmentAdjuster(double cap) implements PrimaryAccrualAssignmentStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(PrimaryAccrualAssignment item, double value) {
        return Math.min(value, cap);
    }
}
