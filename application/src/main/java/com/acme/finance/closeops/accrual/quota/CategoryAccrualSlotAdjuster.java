package com.acme.finance.closeops.accrual.quota;

import java.util.Map;

public record CategoryAccrualSlotAdjuster(Map<String, Double> factors) implements AccrualSlotAdjuster {
    @Override
    public String describe() {
        return "by category";
    }

    @Override
    public double adjust(AccrualSlot item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
