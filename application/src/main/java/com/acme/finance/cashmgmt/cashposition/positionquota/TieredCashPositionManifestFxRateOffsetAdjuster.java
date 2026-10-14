package com.acme.finance.cashmgmt.cashposition.positionquota;

public record TieredCashPositionManifestFxRateOffsetAdjuster(
        double weight) implements TieredCashPositionManifestFactor {
    @Override
    public String describe() {
        return String.format("plus fx rate times %s", weight);
    }

    @Override
    public double adjust(TieredCashPositionManifest item, double value) {
        return value + item.getFxRate() * weight;
    }
}
