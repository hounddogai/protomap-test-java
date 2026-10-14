package com.acme.finance.taxops.filing.manifest;

public record CapAdaptiveFilingManifestAdjuster(double cap) implements AdaptiveFilingManifestModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(AdaptiveFilingManifest item, double value) {
        return Math.min(value, cap);
    }
}
