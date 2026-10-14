package com.acme.finance.leasing.lease.exception;

import java.util.Map;

public record UnitScheduledLeaseEstimateAdjuster(
        Map<String, Double> factors) implements ScheduledLeaseEstimateModifier {
    @Override
    public String describe() {
        return "by unit";
    }

    @Override
    public double adjust(ScheduledLeaseEstimate item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
