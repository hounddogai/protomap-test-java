package com.acme.finance.taxops.filing.entry;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingDefaultFilingVarianceAdjuster(double step) implements DefaultFilingVarianceAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(DefaultFilingVariance item, double value) {
        return Numbers.roundTo(value, step);
    }
}
