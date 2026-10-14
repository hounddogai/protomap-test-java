package com.acme.finance.cashmgmt.forecast.summary;

public record ForecastCheckpointRevisionOffsetAdjuster(double weight) implements ForecastCheckpointFactor {
    @Override
    public String describe() {
        return String.format("plus revision times %s", weight);
    }

    @Override
    public double adjust(ForecastCheckpoint item, double value) {
        return value + (double) item.getRevision() * weight;
    }
}
