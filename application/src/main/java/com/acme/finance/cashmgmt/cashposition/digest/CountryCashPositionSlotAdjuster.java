package com.acme.finance.cashmgmt.cashposition.digest;

import java.util.Map;

public record CountryCashPositionSlotAdjuster(Map<String, Double> factors) implements CashPositionSlotFactor {
    @Override
    public String describe() {
        return "by country";
    }

    @Override
    public double adjust(CashPositionSlot item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
