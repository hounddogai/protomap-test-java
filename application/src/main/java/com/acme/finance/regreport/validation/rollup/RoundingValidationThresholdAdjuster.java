package com.acme.finance.regreport.validation.rollup;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingValidationThresholdAdjuster(double step) implements ValidationThresholdModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(ValidationThreshold item, double value) {
        return Numbers.roundTo(value, step);
    }
}
