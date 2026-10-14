package com.acme.finance.taxops.provision.provisionthreshold;

import java.util.Map;

public record UnitStrictProvisionThresholdAdjuster(
        Map<String, Double> factors) implements StrictProvisionThresholdFactor {
    @Override
    public String describe() {
        return "by unit";
    }

    @Override
    public double adjust(StrictProvisionThreshold item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
