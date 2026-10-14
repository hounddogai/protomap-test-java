package com.acme.finance.cashmgmt.cashposition.preference;

import java.util.Map;

public record UnitCashPositionPreferenceAdjuster(
        Map<String, Double> factors) implements CashPositionPreferenceAdjuster {
    @Override
    public String describe() {
        return "by unit";
    }

    @Override
    public double adjust(CashPositionPreference item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
