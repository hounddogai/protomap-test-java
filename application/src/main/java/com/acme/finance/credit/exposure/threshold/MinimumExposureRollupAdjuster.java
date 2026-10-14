package com.acme.finance.credit.exposure.threshold;

public record MinimumExposureRollupAdjuster(double minimum) implements ExposureRollupFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(ExposureRollup item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
