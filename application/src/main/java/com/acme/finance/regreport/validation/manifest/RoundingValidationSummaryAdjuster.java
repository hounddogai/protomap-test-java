package com.acme.finance.regreport.validation.manifest;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingValidationSummaryAdjuster(double step) implements ValidationSummaryModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(ValidationSummary item, double value) {
        return Numbers.roundTo(value, step);
    }
}
