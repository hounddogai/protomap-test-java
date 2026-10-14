package com.acme.finance.taxops.provision.preference;

import java.util.Map;

public record SegmentRollingProvisionSummaryAdjuster(
        Map<String, Double> factors) implements RollingProvisionSummaryFactor {
    @Override
    public String describe() {
        return "by segment";
    }

    @Override
    public double adjust(RollingProvisionSummary item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
