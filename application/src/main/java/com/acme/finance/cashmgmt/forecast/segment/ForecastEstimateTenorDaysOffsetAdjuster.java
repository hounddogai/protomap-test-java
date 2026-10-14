package com.acme.finance.cashmgmt.forecast.segment;

public record ForecastEstimateTenorDaysOffsetAdjuster(double weight) implements ForecastEstimateStep {
    @Override
    public String describe() {
        return String.format("plus tenor days times %s", weight);
    }

    @Override
    public double adjust(ForecastEstimate item, double value) {
        return value + (double) item.getTenorDays() * weight;
    }
}
