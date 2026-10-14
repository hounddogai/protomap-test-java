package com.acme.finance.credit.exposure.exposuresegment;

public record CapExposureTargetAdjuster(double cap) implements ExposureTargetAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(ExposureTarget item, double value) {
        return Math.min(value, cap);
    }
}
