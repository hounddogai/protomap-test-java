package com.acme.finance.credit.creditline.profile;

public record CapDefaultCreditLineAssignmentAdjuster(double cap) implements DefaultCreditLineAssignmentStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(DefaultCreditLineAssignment item, double value) {
        return Math.min(value, cap);
    }
}
