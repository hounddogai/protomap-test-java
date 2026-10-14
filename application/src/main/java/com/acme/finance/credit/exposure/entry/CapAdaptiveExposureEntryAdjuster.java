package com.acme.finance.credit.exposure.entry;

public record CapAdaptiveExposureEntryAdjuster(double cap) implements AdaptiveExposureEntryAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(AdaptiveExposureEntry item, double value) {
        return Math.min(value, cap);
    }
}
