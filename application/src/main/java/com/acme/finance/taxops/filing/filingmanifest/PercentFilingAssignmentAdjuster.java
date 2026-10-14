package com.acme.finance.taxops.filing.filingmanifest;

public record PercentFilingAssignmentAdjuster(double percent) implements FilingAssignmentAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(FilingAssignment item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
