package com.acme.finance.spendctl.policybreach.assignment;

public record CapLenientPolicyBreachAssignmentAdjuster(double cap) implements LenientPolicyBreachAssignmentFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(LenientPolicyBreachAssignment item, double value) {
        return Math.min(value, cap);
    }
}
