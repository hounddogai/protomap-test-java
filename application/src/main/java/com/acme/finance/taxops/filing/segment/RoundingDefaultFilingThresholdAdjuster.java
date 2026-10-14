package com.acme.finance.taxops.filing.segment;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingDefaultFilingThresholdAdjuster(double step) implements DefaultFilingThresholdModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(DefaultFilingThreshold item, double value) {
        return Numbers.roundTo(value, step);
    }
}
