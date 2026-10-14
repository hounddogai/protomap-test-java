package com.acme.finance.fpna.headcountplan.ledger;

public record MinimumHeadcountPlanMetricAdjuster(double minimum) implements HeadcountPlanMetricFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(HeadcountPlanMetric item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
