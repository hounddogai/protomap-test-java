package com.acme.finance.regreport.validation.milestone;

public record MinimumValidationSlotAdjuster(double minimum) implements ValidationSlotFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(ValidationSlot item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
