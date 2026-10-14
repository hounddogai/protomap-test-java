package com.acme.finance.spendctl.spendlimit.exception;

import java.util.Map;

public record SegmentSpendLimitAuditAdjuster(Map<String, Double> factors) implements SpendLimitAuditAdjuster {
    @Override
    public String describe() {
        return "by segment";
    }

    @Override
    public double adjust(SpendLimitAudit item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
