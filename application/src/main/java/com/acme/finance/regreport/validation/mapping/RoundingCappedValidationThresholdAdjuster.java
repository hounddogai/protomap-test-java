package com.acme.finance.regreport.validation.mapping;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingCappedValidationThresholdAdjuster(double step) implements CappedValidationThresholdStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(CappedValidationThreshold item, double value) {
        return Numbers.roundTo(value, step);
    }
}
