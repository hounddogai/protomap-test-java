package com.acme.finance.fpna.headcountplan.batch;

public record CapAdaptiveHeadcountPlanBatchAdjuster(double cap) implements AdaptiveHeadcountPlanBatchStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(AdaptiveHeadcountPlanBatch item, double value) {
        return Math.min(value, cap);
    }
}
