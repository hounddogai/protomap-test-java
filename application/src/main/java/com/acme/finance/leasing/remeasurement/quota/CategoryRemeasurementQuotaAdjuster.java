package com.acme.finance.leasing.remeasurement.quota;

import java.util.Map;

public record CategoryRemeasurementQuotaAdjuster(Map<String, Double> factors) implements RemeasurementQuotaAdjuster {
    @Override
    public String describe() {
        return "by category";
    }

    @Override
    public double adjust(RemeasurementQuota item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
