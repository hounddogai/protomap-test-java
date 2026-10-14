package com.acme.finance.regreport.validation.rollup;

public record MinimumRegionalValidationTargetAdjuster(double minimum) implements RegionalValidationTargetStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(RegionalValidationTarget item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
