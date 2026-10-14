package com.acme.finance.fpna.headcountplan.metric;

public record PercentPendingHeadcountPlanMetricAdjuster(double percent) implements PendingHeadcountPlanMetricFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(PendingHeadcountPlanMetric item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
