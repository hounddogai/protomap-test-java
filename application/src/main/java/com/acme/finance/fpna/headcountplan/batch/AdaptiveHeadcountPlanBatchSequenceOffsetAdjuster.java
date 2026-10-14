package com.acme.finance.fpna.headcountplan.batch;

public record AdaptiveHeadcountPlanBatchSequenceOffsetAdjuster(
        double weight) implements AdaptiveHeadcountPlanBatchStep {
    @Override
    public String describe() {
        return String.format("plus sequence times %s", weight);
    }

    @Override
    public double adjust(AdaptiveHeadcountPlanBatch item, double value) {
        return value + (double) item.getSequence() * weight;
    }
}
