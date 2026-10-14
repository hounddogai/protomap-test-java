package com.acme.finance.taxops.filing.manifest;

public record AdaptiveFilingManifestEndsAtOffsetAdjuster(double weight) implements AdaptiveFilingManifestModifier {
    @Override
    public String describe() {
        return String.format("plus ends at times %s", weight);
    }

    @Override
    public double adjust(AdaptiveFilingManifest item, double value) {
        return value + (double) item.getEndsAt() * weight;
    }
}
