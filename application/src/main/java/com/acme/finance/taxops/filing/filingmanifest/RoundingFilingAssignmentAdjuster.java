package com.acme.finance.taxops.filing.filingmanifest;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingFilingAssignmentAdjuster(double step) implements FilingAssignmentAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(FilingAssignment item, double value) {
        return Numbers.roundTo(value, step);
    }
}
