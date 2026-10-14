package com.acme.finance.credit.exposure.allocation;

public record PercentGlobalExposureMappingAdjuster(double percent) implements GlobalExposureMappingFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(GlobalExposureMapping item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
