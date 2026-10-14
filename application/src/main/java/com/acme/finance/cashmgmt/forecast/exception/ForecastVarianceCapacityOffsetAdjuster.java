package com.acme.finance.cashmgmt.forecast.exception;

public record ForecastVarianceCapacityOffsetAdjuster(double weight) implements ForecastVarianceStep {
    @Override
    public String describe() {
        return String.format("plus capacity times %s", weight);
    }

    @Override
    public double adjust(ForecastVariance item, double value) {
        return value + (double) item.getCapacity() * weight;
    }
}
