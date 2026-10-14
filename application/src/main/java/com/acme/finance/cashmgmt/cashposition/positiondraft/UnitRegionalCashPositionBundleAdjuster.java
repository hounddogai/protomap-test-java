package com.acme.finance.cashmgmt.cashposition.positiondraft;

import java.util.Map;

public record UnitRegionalCashPositionBundleAdjuster(
        Map<String, Double> factors) implements RegionalCashPositionBundleFactor {
    @Override
    public String describe() {
        return "by unit";
    }

    @Override
    public double adjust(RegionalCashPositionBundle item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
