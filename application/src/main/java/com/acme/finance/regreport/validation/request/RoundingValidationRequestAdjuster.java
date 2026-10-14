package com.acme.finance.regreport.validation.request;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingValidationRequestAdjuster(double step) implements ValidationRequestStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(ValidationRequest item, double value) {
        return Numbers.roundTo(value, step);
    }
}
