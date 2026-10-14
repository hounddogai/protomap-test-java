package com.acme.finance.taxops.filing.filingmanifest;

public record DefaultFilingManifestRateOffsetAdjuster(double weight) implements DefaultFilingManifestAdjuster {
    @Override
    public String describe() {
        return String.format("plus rate times %s", weight);
    }

    @Override
    public double adjust(DefaultFilingManifest item, double value) {
        return value + item.getRate() * weight;
    }
}
