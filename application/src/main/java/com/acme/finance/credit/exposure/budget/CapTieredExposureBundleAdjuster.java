package com.acme.finance.credit.exposure.budget;

public record CapTieredExposureBundleAdjuster(double cap) implements TieredExposureBundleStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(TieredExposureBundle item, double value) {
        return Math.min(value, cap);
    }
}
