package com.acme.finance.leasing.remeasurement.score;

public record LenientRemeasurementForecastGraceDaysOffsetAdjuster(
        double weight) implements LenientRemeasurementForecastStep {
    @Override
    public String describe() {
        return String.format("plus grace days times %s", weight);
    }

    @Override
    public double adjust(LenientRemeasurementForecast item, double value) {
        return value + (double) item.getGraceDays() * weight;
    }
}
