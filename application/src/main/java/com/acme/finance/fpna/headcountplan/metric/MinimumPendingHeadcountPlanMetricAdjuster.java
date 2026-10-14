package com.acme.finance.fpna.headcountplan.metric;

public record MinimumPendingHeadcountPlanMetricAdjuster(double minimum) implements PendingHeadcountPlanMetricFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(PendingHeadcountPlanMetric item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
