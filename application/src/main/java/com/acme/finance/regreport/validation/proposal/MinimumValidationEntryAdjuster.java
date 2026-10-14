package com.acme.finance.regreport.validation.proposal;

public record MinimumValidationEntryAdjuster(double minimum) implements ValidationEntryFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(ValidationEntry item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
