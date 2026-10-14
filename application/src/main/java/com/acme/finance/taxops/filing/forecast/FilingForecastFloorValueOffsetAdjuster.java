package com.acme.finance.taxops.filing.forecast;

public record FilingForecastFloorValueOffsetAdjuster(double weight) implements FilingForecastAdjuster {
    @Override
    public String describe() {
        return String.format("plus floor value times %s", weight);
    }

    @Override
    public double adjust(FilingForecast item, double value) {
        return value + item.getFloorValue() * weight;
    }
}
