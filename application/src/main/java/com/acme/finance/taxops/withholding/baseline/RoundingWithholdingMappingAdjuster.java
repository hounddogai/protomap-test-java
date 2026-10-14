package com.acme.finance.taxops.withholding.baseline;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingWithholdingMappingAdjuster(double step) implements WithholdingMappingStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(WithholdingMapping item, double value) {
        return Numbers.roundTo(value, step);
    }
}
