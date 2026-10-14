package com.acme.finance.credit.exposure.defaultexposurebundle;

public record MinimumLegacyExposureBundleAdjuster(double minimum) implements LegacyExposureBundleAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(LegacyExposureBundle item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
