package com.acme.finance.regreport.validation.mapping;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingValidationMappingAdjuster(double step) implements ValidationMappingAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(ValidationMapping item, double value) {
        return Numbers.roundTo(value, step);
    }
}
