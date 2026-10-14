package com.acme.finance.closeops.accrual.manifest;

import java.util.Map;

public record TitleAccrualEntryAdjuster(Map<String, Double> factors) implements AccrualEntryStep {
    @Override
    public String describe() {
        return "by title";
    }

    @Override
    public double adjust(AccrualEntry item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
