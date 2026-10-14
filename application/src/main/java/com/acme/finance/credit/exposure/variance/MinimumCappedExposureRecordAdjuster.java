package com.acme.finance.credit.exposure.variance;

public record MinimumCappedExposureRecordAdjuster(double minimum) implements CappedExposureRecordStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(CappedExposureRecord item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
