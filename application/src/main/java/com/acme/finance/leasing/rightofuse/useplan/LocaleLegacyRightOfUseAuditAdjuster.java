package com.acme.finance.leasing.rightofuse.useplan;

import java.util.Map;

public record LocaleLegacyRightOfUseAuditAdjuster(Map<String, Double> factors) implements LegacyRightOfUseAuditFactor {
    @Override
    public String describe() {
        return "by locale";
    }

    @Override
    public double adjust(LegacyRightOfUseAudit item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
