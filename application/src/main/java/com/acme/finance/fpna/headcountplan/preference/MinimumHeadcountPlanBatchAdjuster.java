package com.acme.finance.fpna.headcountplan.preference;

public record MinimumHeadcountPlanBatchAdjuster(double minimum) implements HeadcountPlanBatchAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(HeadcountPlanBatch item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
