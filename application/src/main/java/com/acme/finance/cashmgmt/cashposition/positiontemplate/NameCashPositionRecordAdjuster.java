package com.acme.finance.cashmgmt.cashposition.positiontemplate;

import java.util.Map;

public record NameCashPositionRecordAdjuster(Map<String, Double> factors) implements CashPositionRecordAdjuster {
    @Override
    public String describe() {
        return "by name";
    }

    @Override
    public double adjust(CashPositionRecord item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
