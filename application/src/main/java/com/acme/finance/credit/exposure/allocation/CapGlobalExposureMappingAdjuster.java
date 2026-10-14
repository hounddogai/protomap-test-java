package com.acme.finance.credit.exposure.allocation;

public record CapGlobalExposureMappingAdjuster(double cap) implements GlobalExposureMappingFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(GlobalExposureMapping item, double value) {
        return Math.min(value, cap);
    }
}
