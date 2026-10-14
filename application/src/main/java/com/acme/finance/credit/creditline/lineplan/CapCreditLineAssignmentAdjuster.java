package com.acme.finance.credit.creditline.lineplan;

public record CapCreditLineAssignmentAdjuster(double cap) implements CreditLineAssignmentFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(CreditLineAssignment item, double value) {
        return Math.min(value, cap);
    }
}
