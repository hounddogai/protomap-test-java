package com.acme.finance.regreport.validation.validationmapping;

public record CapSeasonalValidationDigestAdjuster(double cap) implements SeasonalValidationDigestFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(SeasonalValidationDigest item, double value) {
        return Math.min(value, cap);
    }
}
