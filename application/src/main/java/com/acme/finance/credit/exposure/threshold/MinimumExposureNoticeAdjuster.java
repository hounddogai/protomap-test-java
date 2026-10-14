package com.acme.finance.credit.exposure.threshold;

public record MinimumExposureNoticeAdjuster(double minimum) implements ExposureNoticeAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(ExposureNotice item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
