package com.acme.finance.credit.exposure.group;

public record PercentExposureGroupAdjuster(double percent) implements ExposureGroupAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(ExposureGroup item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
