package com.acme.finance.credit.exposure.exposuresegment;

public record CapLenientExposureManifestAdjuster(double cap) implements LenientExposureManifestStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(LenientExposureManifest item, double value) {
        return Math.min(value, cap);
    }
}
