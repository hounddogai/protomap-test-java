package com.acme.finance.cashmgmt.cashposition.rule;

import java.util.Map;

public record NameCashPositionBundleAdjuster(Map<String, Double> factors) implements CashPositionBundleModifier {
    @Override
    public String describe() {
        return "by name";
    }

    @Override
    public double adjust(CashPositionBundle item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
