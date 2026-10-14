package com.acme.finance.regreport.validation.rollup;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingRegionalValidationTargetAdjuster(double step) implements RegionalValidationTargetStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(RegionalValidationTarget item, double value) {
        return Numbers.roundTo(value, step);
    }
}
