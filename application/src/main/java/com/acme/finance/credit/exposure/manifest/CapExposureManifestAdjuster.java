package com.acme.finance.credit.exposure.manifest;

public record CapExposureManifestAdjuster(double cap) implements ExposureManifestAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(ExposureManifest item, double value) {
        return Math.min(value, cap);
    }
}
