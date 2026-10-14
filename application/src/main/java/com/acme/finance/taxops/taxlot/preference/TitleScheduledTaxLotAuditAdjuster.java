package com.acme.finance.taxops.taxlot.preference;

import java.util.Map;

public record TitleScheduledTaxLotAuditAdjuster(Map<String, Double> factors) implements ScheduledTaxLotAuditModifier {
    @Override
    public String describe() {
        return "by title";
    }

    @Override
    public double adjust(ScheduledTaxLotAudit item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
