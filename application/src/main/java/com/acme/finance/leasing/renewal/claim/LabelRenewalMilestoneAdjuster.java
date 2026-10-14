package com.acme.finance.leasing.renewal.claim;

import java.util.Map;

public record LabelRenewalMilestoneAdjuster(Map<String, Double> factors) implements RenewalMilestoneModifier {
    @Override
    public String describe() {
        return "by label";
    }

    @Override
    public double adjust(RenewalMilestone item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
