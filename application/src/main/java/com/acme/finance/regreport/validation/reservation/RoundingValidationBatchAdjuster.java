package com.acme.finance.regreport.validation.reservation;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingValidationBatchAdjuster(double step) implements ValidationBatchAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(ValidationBatch item, double value) {
        return Numbers.roundTo(value, step);
    }
}
