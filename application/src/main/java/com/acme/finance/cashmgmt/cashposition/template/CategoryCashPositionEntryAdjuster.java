package com.acme.finance.cashmgmt.cashposition.template;

import java.util.Map;

public record CategoryCashPositionEntryAdjuster(Map<String, Double> factors) implements CashPositionEntryFactor {
    @Override
    public String describe() {
        return "by category";
    }

    @Override
    public double adjust(CashPositionEntry item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
