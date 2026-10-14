package com.acme.finance.cashmgmt.cashposition.positionquota;

import java.util.ArrayList;
import java.util.List;

public record TieredCashPositionManifestFxRateRangeRule(
        double min,
        double max) implements TieredCashPositionManifestRule {
    @Override
    public List<String> check(TieredCashPositionManifest item) {
        double value = item.getFxRate();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("fx rate %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
