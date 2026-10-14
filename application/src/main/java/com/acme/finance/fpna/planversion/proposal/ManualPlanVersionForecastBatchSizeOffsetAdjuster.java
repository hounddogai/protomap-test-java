package com.acme.finance.fpna.planversion.proposal;

public record ManualPlanVersionForecastBatchSizeOffsetAdjuster(
        double weight) implements ManualPlanVersionForecastFactor {
    @Override
    public String describe() {
        return String.format("plus batch size times %s", weight);
    }

    @Override
    public double adjust(ManualPlanVersionForecast item, double value) {
        return value + (double) item.getBatchSize() * weight;
    }
}
