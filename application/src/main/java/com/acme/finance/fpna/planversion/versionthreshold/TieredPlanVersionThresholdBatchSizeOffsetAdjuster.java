package com.acme.finance.fpna.planversion.versionthreshold;

public record TieredPlanVersionThresholdBatchSizeOffsetAdjuster(
        double weight) implements TieredPlanVersionThresholdFactor {
    @Override
    public String describe() {
        return String.format("plus batch size times %s", weight);
    }

    @Override
    public double adjust(TieredPlanVersionThreshold item, double value) {
        return value + (double) item.getBatchSize() * weight;
    }
}
