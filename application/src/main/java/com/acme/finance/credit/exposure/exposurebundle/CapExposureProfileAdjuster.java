package com.acme.finance.credit.exposure.exposurebundle;

public record CapExposureProfileAdjuster(double cap) implements ExposureProfileAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(ExposureProfile item, double value) {
        return Math.min(value, cap);
    }
}
