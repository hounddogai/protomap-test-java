package com.acme.finance.taxops.filing.manifest;

public record PercentAdaptiveFilingManifestAdjuster(double percent) implements AdaptiveFilingManifestModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(AdaptiveFilingManifest item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
