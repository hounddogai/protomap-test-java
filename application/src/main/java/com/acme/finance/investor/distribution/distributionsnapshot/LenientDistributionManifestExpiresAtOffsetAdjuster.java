package com.acme.finance.investor.distribution.distributionsnapshot;

public record LenientDistributionManifestExpiresAtOffsetAdjuster(
        double weight) implements LenientDistributionManifestModifier {
    @Override
    public String describe() {
        return String.format("plus expires at times %s", weight);
    }

    @Override
    public double adjust(LenientDistributionManifest item, double value) {
        return value + (double) item.getExpiresAt() * weight;
    }
}
