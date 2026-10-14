package com.acme.finance.credit.exposure.exposuresegment;

public record PercentGlobalExposureEntryAdjuster(double percent) implements GlobalExposureEntryModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(GlobalExposureEntry item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
