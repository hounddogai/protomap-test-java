package com.acme.finance.taxops.filing.segment;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingLegacyFilingThresholdAdjuster(double step) implements LegacyFilingThresholdModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(LegacyFilingThreshold item, double value) {
        return Numbers.roundTo(value, step);
    }
}
