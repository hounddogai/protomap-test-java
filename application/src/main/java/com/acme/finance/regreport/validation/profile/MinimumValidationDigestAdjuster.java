package com.acme.finance.regreport.validation.profile;

public record MinimumValidationDigestAdjuster(double minimum) implements ValidationDigestAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(ValidationDigest item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
