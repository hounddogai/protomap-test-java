package com.acme.finance.credit.exposure.forecast;

public record MinimumExposureEntryAdjuster(double minimum) implements ExposureEntryFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(ExposureEntry item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
