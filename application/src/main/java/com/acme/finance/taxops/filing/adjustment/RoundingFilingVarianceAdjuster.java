package com.acme.finance.taxops.filing.adjustment;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingFilingVarianceAdjuster(double step) implements FilingVarianceAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(FilingVariance item, double value) {
        return Numbers.roundTo(value, step);
    }
}
