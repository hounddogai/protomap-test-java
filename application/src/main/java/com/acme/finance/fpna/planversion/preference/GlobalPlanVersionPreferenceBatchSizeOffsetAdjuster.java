package com.acme.finance.fpna.planversion.preference;

public record GlobalPlanVersionPreferenceBatchSizeOffsetAdjuster(
        double weight) implements GlobalPlanVersionPreferenceFactor {
    @Override
    public String describe() {
        return String.format("plus batch size times %s", weight);
    }

    @Override
    public double adjust(GlobalPlanVersionPreference item, double value) {
        return value + (double) item.getBatchSize() * weight;
    }
}
