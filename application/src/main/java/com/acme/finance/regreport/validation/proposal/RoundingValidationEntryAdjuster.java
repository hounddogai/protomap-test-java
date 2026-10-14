package com.acme.finance.regreport.validation.proposal;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingValidationEntryAdjuster(double step) implements ValidationEntryFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(ValidationEntry item, double value) {
        return Numbers.roundTo(value, step);
    }
}
