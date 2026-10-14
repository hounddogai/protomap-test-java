package com.acme.finance.regreport.validation.manifest;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingValidationClaimAdjuster(double step) implements ValidationClaimFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(ValidationClaim item, double value) {
        return Numbers.roundTo(value, step);
    }
}
