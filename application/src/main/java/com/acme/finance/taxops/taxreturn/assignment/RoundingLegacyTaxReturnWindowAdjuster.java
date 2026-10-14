package com.acme.finance.taxops.taxreturn.assignment;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingLegacyTaxReturnWindowAdjuster(double step) implements LegacyTaxReturnWindowStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(LegacyTaxReturnWindow item, double value) {
        return Numbers.roundTo(value, step);
    }
}
