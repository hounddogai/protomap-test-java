package com.acme.finance.taxops.filing.filingmanifest;

public record CapDefaultFilingManifestAdjuster(double cap) implements DefaultFilingManifestAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(DefaultFilingManifest item, double value) {
        return Math.min(value, cap);
    }
}
