package com.acme.finance.regreport.validation.manifest;

public record MinimumValidationClaimAdjuster(double minimum) implements ValidationClaimFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(ValidationClaim item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
