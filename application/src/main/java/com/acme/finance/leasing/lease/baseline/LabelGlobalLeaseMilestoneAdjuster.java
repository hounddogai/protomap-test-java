package com.acme.finance.leasing.lease.baseline;

import java.util.Map;

public record LabelGlobalLeaseMilestoneAdjuster(Map<String, Double> factors) implements GlobalLeaseMilestoneFactor {
    @Override
    public String describe() {
        return "by label";
    }

    @Override
    public double adjust(GlobalLeaseMilestone item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
