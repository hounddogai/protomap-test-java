package com.acme.finance.cashmgmt.cashposition.digest;

import java.util.Map;

public record UnitCashPositionAllocationAdjuster(Map<String, Double> factors) implements CashPositionAllocationFactor {
    @Override
    public String describe() {
        return "by unit";
    }

    @Override
    public double adjust(CashPositionAllocation item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
