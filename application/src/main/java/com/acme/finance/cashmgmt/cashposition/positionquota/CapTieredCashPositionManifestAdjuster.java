package com.acme.finance.cashmgmt.cashposition.positionquota;

public record CapTieredCashPositionManifestAdjuster(double cap) implements TieredCashPositionManifestFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(TieredCashPositionManifest item, double value) {
        return Math.min(value, cap);
    }
}
