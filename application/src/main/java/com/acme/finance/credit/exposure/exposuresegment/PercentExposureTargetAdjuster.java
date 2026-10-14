package com.acme.finance.credit.exposure.exposuresegment;

public record PercentExposureTargetAdjuster(double percent) implements ExposureTargetAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(ExposureTarget item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
