package com.acme.finance.regreport.validation.digest;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingLegacyValidationDigestAdjuster(double step) implements LegacyValidationDigestStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(LegacyValidationDigest item, double value) {
        return Numbers.roundTo(value, step);
    }
}
