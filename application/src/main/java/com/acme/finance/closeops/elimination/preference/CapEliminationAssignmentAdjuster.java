package com.acme.finance.closeops.elimination.preference;

public record CapEliminationAssignmentAdjuster(double cap) implements EliminationAssignmentAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(EliminationAssignment item, double value) {
        return Math.min(value, cap);
    }
}
