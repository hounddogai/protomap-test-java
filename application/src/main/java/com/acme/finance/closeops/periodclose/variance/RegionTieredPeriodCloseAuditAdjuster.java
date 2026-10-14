package com.acme.finance.closeops.periodclose.variance;

import java.util.Map;

public record RegionTieredPeriodCloseAuditAdjuster(
        Map<String, Double> factors) implements TieredPeriodCloseAuditFactor {
    @Override
    public String describe() {
        return "by region";
    }

    @Override
    public double adjust(TieredPeriodCloseAudit item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
