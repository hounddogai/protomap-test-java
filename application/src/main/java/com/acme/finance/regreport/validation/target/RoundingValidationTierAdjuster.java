package com.acme.finance.regreport.validation.target;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingValidationTierAdjuster(double step) implements ValidationTierFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(ValidationTier item, double value) {
        return Numbers.roundTo(value, step);
    }
}
