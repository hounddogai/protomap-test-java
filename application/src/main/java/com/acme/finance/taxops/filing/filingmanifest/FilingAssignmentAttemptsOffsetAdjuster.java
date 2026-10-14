package com.acme.finance.taxops.filing.filingmanifest;

public record FilingAssignmentAttemptsOffsetAdjuster(double weight) implements FilingAssignmentAdjuster {
    @Override
    public String describe() {
        return String.format("plus attempts times %s", weight);
    }

    @Override
    public double adjust(FilingAssignment item, double value) {
        return value + (double) item.getAttempts() * weight;
    }
}
