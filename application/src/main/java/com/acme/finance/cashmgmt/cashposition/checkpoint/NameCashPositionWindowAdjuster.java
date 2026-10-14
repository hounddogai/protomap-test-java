package com.acme.finance.cashmgmt.cashposition.checkpoint;

import java.util.Map;

public record NameCashPositionWindowAdjuster(Map<String, Double> factors) implements CashPositionWindowModifier {
    @Override
    public String describe() {
        return "by name";
    }

    @Override
    public double adjust(CashPositionWindow item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
