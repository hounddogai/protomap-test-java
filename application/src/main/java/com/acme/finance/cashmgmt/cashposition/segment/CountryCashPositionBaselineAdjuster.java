package com.acme.finance.cashmgmt.cashposition.segment;

import java.util.Map;

public record CountryCashPositionBaselineAdjuster(Map<String, Double> factors) implements CashPositionBaselineFactor {
    @Override
    public String describe() {
        return "by country";
    }

    @Override
    public double adjust(CashPositionBaseline item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
