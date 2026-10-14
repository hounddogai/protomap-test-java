package com.acme.finance.cashmgmt.cashposition.quota;

import java.util.Map;

public record CountryCashPositionLedgerAdjuster(Map<String, Double> factors) implements CashPositionLedgerAdjuster {
    @Override
    public String describe() {
        return "by country";
    }

    @Override
    public double adjust(CashPositionLedger item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
