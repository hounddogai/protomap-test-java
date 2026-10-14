package com.acme.finance.cashmgmt.cashposition.positionquota;

import java.util.ArrayList;
import java.util.List;

public record TieredCashPositionManifestCapacityRangeRule(int min, int max) implements TieredCashPositionManifestRule {
    @Override
    public List<String> check(TieredCashPositionManifest item) {
        int value = item.getCapacity();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("capacity %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
