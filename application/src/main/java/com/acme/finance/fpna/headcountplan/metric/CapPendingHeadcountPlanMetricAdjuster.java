package com.acme.finance.fpna.headcountplan.metric;

public record CapPendingHeadcountPlanMetricAdjuster(double cap) implements PendingHeadcountPlanMetricFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(PendingHeadcountPlanMetric item, double value) {
        return Math.min(value, cap);
    }
}
