package com.acme.finance.revrec.deferral.assignment;

import java.util.Map;

public record RegionScheduledDeferralAssignmentAdjuster(
        Map<String, Double> factors) implements ScheduledDeferralAssignmentStep {
    @Override
    public String describe() {
        return "by region";
    }

    @Override
    public double adjust(ScheduledDeferralAssignment item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
