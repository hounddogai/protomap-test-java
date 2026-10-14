package com.acme.finance.regreport.validation.validationmapping;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingSeasonalValidationDigestAdjuster(double step) implements SeasonalValidationDigestFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(SeasonalValidationDigest item, double value) {
        return Numbers.roundTo(value, step);
    }
}
