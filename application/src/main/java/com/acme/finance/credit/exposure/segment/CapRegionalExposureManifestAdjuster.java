package com.acme.finance.credit.exposure.segment;

public record CapRegionalExposureManifestAdjuster(double cap) implements RegionalExposureManifestAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(RegionalExposureManifest item, double value) {
        return Math.min(value, cap);
    }
}
