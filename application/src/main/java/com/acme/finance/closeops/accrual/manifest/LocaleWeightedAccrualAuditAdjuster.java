package com.acme.finance.closeops.accrual.manifest;

import java.util.Map;

public record LocaleWeightedAccrualAuditAdjuster(Map<String, Double> factors) implements WeightedAccrualAuditAdjuster {
    @Override
    public String describe() {
        return "by locale";
    }

    @Override
    public double adjust(WeightedAccrualAudit item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
