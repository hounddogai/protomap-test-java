package com.acme.finance.credit.exposure.exposurebundle;

public record PercentFallbackExposureMappingAdjuster(double percent) implements FallbackExposureMappingModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(FallbackExposureMapping item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
