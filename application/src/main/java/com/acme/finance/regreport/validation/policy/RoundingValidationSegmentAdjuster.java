package com.acme.finance.regreport.validation.policy;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingValidationSegmentAdjuster(double step) implements ValidationSegmentStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(ValidationSegment item, double value) {
        return Numbers.roundTo(value, step);
    }
}
