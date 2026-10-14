package com.acme.finance.credit.exposure.snapshot;

public record MinimumExposurePlanAdjuster(double minimum) implements ExposurePlanStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(ExposurePlan item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
