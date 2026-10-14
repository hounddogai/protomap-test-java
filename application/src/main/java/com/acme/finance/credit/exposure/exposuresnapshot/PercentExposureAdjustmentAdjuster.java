package com.acme.finance.credit.exposure.exposuresnapshot;

public record PercentExposureAdjustmentAdjuster(double percent) implements ExposureAdjustmentFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(ExposureAdjustment item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
