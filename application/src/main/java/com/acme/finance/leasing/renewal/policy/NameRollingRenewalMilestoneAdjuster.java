package com.acme.finance.leasing.renewal.policy;

import java.util.Map;

public record NameRollingRenewalMilestoneAdjuster(
        Map<String, Double> factors) implements RollingRenewalMilestoneModifier {
    @Override
    public String describe() {
        return "by name";
    }

    @Override
    public double adjust(RollingRenewalMilestone item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
