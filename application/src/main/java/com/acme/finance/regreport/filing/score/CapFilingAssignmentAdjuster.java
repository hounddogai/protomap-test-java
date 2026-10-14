package com.acme.finance.regreport.filing.score;

public record CapFilingAssignmentAdjuster(double cap) implements FilingAssignmentAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(FilingAssignment item, double value) {
        return Math.min(value, cap);
    }
}
