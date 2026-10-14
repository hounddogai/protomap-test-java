package com.acme.finance.investor.nav.review;

public record CapNavManifestAdjuster(double cap) implements NavManifestModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(NavManifest item, double value) {
        return Math.min(value, cap);
    }
}
