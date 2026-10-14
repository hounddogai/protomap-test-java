package com.acme.finance.leasing.lease.leaseplan;

import java.util.Map;

public record LabelRegionalLeasePlanAdjuster(Map<String, Double> factors) implements RegionalLeasePlanStep {
    @Override
    public String describe() {
        return "by label";
    }

    @Override
    public double adjust(RegionalLeasePlan item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
