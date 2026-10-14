package com.acme.finance.credit.exposure.manifest;

public record MinimumExposureManifestAdjuster(double minimum) implements ExposureManifestAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(ExposureManifest item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
