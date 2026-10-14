package com.acme.finance.cashmgmt.cashposition.positionquota;

import java.util.Map;

public record LabelTieredCashPositionManifestAdjuster(
        Map<String, Double> factors) implements TieredCashPositionManifestFactor {
    @Override
    public String describe() {
        return "by label";
    }

    @Override
    public double adjust(TieredCashPositionManifest item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
