package com.acme.finance.cashmgmt.cashposition.positionquota;

public record PercentTieredCashPositionManifestAdjuster(double percent) implements TieredCashPositionManifestFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(TieredCashPositionManifest item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
