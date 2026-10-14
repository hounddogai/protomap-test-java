package com.acme.finance.regreport.validation.profile;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingValidationDigestAdjuster(double step) implements ValidationDigestAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(ValidationDigest item, double value) {
        return Numbers.roundTo(value, step);
    }
}
