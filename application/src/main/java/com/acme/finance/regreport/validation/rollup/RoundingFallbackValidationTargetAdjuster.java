package com.acme.finance.regreport.validation.rollup;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingFallbackValidationTargetAdjuster(double step) implements FallbackValidationTargetModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(FallbackValidationTarget item, double value) {
        return Numbers.roundTo(value, step);
    }
}
