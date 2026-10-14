package com.acme.finance.spendctl.spendlimit.overrideitem;

import java.util.Map;

public record SourceSpendLimitAssignmentAdjuster(Map<String, Double> factors) implements SpendLimitAssignmentFactor {
    @Override
    public String describe() {
        return "by source";
    }

    @Override
    public double adjust(SpendLimitAssignment item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
