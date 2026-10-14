package com.acme.finance.cashmgmt.cashposition.forecast;

import java.util.Map;

public record NameCashPositionTierAdjuster(Map<String, Double> factors) implements CashPositionTierFactor {
    @Override
    public String describe() {
        return "by name";
    }

    @Override
    public double adjust(CashPositionTier item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
