package com.acme.finance.credit.covenant.template;

public record CapCovenantAssignmentAdjuster(double cap) implements CovenantAssignmentAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(CovenantAssignment item, double value) {
        return Math.min(value, cap);
    }
}
