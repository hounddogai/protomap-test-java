package com.acme.finance.investor.distribution.distributionsnapshot;

public record CapLenientDistributionManifestAdjuster(double cap) implements LenientDistributionManifestModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(LenientDistributionManifest item, double value) {
        return Math.min(value, cap);
    }
}
