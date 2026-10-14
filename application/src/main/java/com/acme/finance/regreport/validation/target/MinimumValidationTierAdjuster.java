package com.acme.finance.regreport.validation.target;

public record MinimumValidationTierAdjuster(double minimum) implements ValidationTierFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(ValidationTier item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
