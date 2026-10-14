package com.acme.finance.taxops.provision.provisionexception;

import java.util.Map;

public record LocalePrimaryProvisionSegmentAdjuster(
        Map<String, Double> factors) implements PrimaryProvisionSegmentAdjuster {
    @Override
    public String describe() {
        return "by locale";
    }

    @Override
    public double adjust(PrimaryProvisionSegment item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
