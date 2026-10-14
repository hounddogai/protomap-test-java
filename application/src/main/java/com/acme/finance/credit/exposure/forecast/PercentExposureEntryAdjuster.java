package com.acme.finance.credit.exposure.forecast;

public record PercentExposureEntryAdjuster(double percent) implements ExposureEntryFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(ExposureEntry item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
