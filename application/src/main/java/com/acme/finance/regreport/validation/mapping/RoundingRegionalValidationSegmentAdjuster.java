package com.acme.finance.regreport.validation.mapping;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingRegionalValidationSegmentAdjuster(double step) implements RegionalValidationSegmentModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(RegionalValidationSegment item, double value) {
        return Numbers.roundTo(value, step);
    }
}
