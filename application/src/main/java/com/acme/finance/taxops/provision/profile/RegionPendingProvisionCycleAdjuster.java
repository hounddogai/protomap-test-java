package com.acme.finance.taxops.provision.profile;

import java.util.Map;

public record RegionPendingProvisionCycleAdjuster(
        Map<String, Double> factors) implements PendingProvisionCycleAdjuster {
    @Override
    public String describe() {
        return "by region";
    }

    @Override
    public double adjust(PendingProvisionCycle item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
