package com.acme.finance.credit.exposure.allocation;

public record CapExposureBundleAdjuster(double cap) implements ExposureBundleModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(ExposureBundle item, double value) {
        return Math.min(value, cap);
    }
}
