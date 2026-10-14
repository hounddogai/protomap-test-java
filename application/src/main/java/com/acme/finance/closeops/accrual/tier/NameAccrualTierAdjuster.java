package com.acme.finance.closeops.accrual.tier;

import java.util.Map;

public record NameAccrualTierAdjuster(Map<String, Double> factors) implements AccrualTierFactor {
    @Override
    public String describe() {
        return "by name";
    }

    @Override
    public double adjust(AccrualTier item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
