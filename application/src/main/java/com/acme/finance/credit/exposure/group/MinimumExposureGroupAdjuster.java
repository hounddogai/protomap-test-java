package com.acme.finance.credit.exposure.group;

public record MinimumExposureGroupAdjuster(double minimum) implements ExposureGroupAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(ExposureGroup item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
