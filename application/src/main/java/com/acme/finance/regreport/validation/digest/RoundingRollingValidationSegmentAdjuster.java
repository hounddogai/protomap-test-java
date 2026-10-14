package com.acme.finance.regreport.validation.digest;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingRollingValidationSegmentAdjuster(double step) implements RollingValidationSegmentStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(RollingValidationSegment item, double value) {
        return Numbers.roundTo(value, step);
    }
}
