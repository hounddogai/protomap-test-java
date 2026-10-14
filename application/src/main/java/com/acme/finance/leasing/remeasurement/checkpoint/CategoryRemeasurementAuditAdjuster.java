package com.acme.finance.leasing.remeasurement.checkpoint;

import java.util.Map;

public record CategoryRemeasurementAuditAdjuster(Map<String, Double> factors) implements RemeasurementAuditModifier {
    @Override
    public String describe() {
        return "by category";
    }

    @Override
    public double adjust(RemeasurementAudit item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
