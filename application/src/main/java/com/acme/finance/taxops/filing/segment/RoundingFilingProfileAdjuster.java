package com.acme.finance.taxops.filing.segment;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingFilingProfileAdjuster(double step) implements FilingProfileStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(FilingProfile item, double value) {
        return Numbers.roundTo(value, step);
    }
}
