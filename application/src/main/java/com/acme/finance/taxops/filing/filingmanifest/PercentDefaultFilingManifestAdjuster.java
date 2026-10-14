package com.acme.finance.taxops.filing.filingmanifest;

public record PercentDefaultFilingManifestAdjuster(double percent) implements DefaultFilingManifestAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(DefaultFilingManifest item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
