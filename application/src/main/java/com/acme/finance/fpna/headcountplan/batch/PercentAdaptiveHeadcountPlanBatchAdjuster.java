package com.acme.finance.fpna.headcountplan.batch;

public record PercentAdaptiveHeadcountPlanBatchAdjuster(double percent) implements AdaptiveHeadcountPlanBatchStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(AdaptiveHeadcountPlanBatch item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
