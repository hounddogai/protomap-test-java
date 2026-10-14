package com.acme.finance.leasing.renewal.draft;

public record CapDefaultRenewalAssignmentAdjuster(double cap) implements DefaultRenewalAssignmentModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(DefaultRenewalAssignment item, double value) {
        return Math.min(value, cap);
    }
}
