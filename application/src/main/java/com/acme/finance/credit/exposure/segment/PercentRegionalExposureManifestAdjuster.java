package com.acme.finance.credit.exposure.segment;

public record PercentRegionalExposureManifestAdjuster(double percent) implements RegionalExposureManifestAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(RegionalExposureManifest item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
