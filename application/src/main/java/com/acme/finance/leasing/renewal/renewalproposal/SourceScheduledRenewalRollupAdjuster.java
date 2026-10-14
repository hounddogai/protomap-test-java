package com.acme.finance.leasing.renewal.renewalproposal;

import java.util.Map;

public record SourceScheduledRenewalRollupAdjuster(Map<String, Double> factors) implements ScheduledRenewalRollupStep {
    @Override
    public String describe() {
        return "by source";
    }

    @Override
    public double adjust(ScheduledRenewalRollup item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
