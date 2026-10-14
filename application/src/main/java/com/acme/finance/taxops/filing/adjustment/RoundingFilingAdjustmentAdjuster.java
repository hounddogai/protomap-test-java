package com.acme.finance.taxops.filing.adjustment;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingFilingAdjustmentAdjuster(double step) implements FilingAdjustmentModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(FilingAdjustment item, double value) {
        return Numbers.roundTo(value, step);
    }
}
