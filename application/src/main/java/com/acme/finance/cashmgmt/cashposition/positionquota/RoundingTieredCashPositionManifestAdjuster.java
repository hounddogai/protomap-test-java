package com.acme.finance.cashmgmt.cashposition.positionquota;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingTieredCashPositionManifestAdjuster(double step) implements TieredCashPositionManifestFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(TieredCashPositionManifest item, double value) {
        return Numbers.roundTo(value, step);
    }
}
