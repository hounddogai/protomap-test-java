package com.acme.finance.regreport.validation.digest;

public record MinimumLegacyValidationDigestAdjuster(double minimum) implements LegacyValidationDigestStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(LegacyValidationDigest item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
