package com.acme.finance.fpna.headcountplan.batch;

public record MinimumAdaptiveHeadcountPlanBatchAdjuster(double minimum) implements AdaptiveHeadcountPlanBatchStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(AdaptiveHeadcountPlanBatch item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
