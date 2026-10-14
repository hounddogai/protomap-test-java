package com.acme.finance.credit.exposure.exposuresegment;

public record MinimumLenientExposureManifestAdjuster(double minimum) implements LenientExposureManifestStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(LenientExposureManifest item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
