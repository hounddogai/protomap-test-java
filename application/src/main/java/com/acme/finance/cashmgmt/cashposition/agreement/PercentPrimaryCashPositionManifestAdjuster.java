package com.acme.finance.cashmgmt.cashposition.agreement;

public record PercentPrimaryCashPositionManifestAdjuster(double percent) implements PrimaryCashPositionManifestFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(PrimaryCashPositionManifest item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
